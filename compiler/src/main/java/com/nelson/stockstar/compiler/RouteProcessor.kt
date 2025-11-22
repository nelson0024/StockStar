package com.nelson.stockstar.compiler

import com.google.devtools.ksp.processing.CodeGenerator
import com.google.devtools.ksp.processing.KSPLogger
import com.google.devtools.ksp.processing.Resolver
import com.google.devtools.ksp.processing.SymbolProcessor
import com.google.devtools.ksp.symbol.KSAnnotated
import com.google.devtools.ksp.symbol.KSFunctionDeclaration
import com.google.devtools.ksp.symbol.KSType
import com.google.devtools.ksp.validate
import com.squareup.kotlinpoet.ClassName
import com.squareup.kotlinpoet.FileSpec
import com.squareup.kotlinpoet.FunSpec
import com.squareup.kotlinpoet.KModifier
import com.squareup.kotlinpoet.TypeSpec
import com.squareup.kotlinpoet.ksp.toClassName
import com.squareup.kotlinpoet.ksp.writeTo

class RouteProcessor(
    private val codeGenerator: CodeGenerator,
    private val logger: KSPLogger
) : SymbolProcessor {

    override fun process(resolver: Resolver): List<KSAnnotated> {
        val symbols = resolver.getSymbolsWithAnnotation("com.nelson.stockstar.core.navigation.Destination")
        val ret = symbols.filter { !it.validate() }.toList()
        val validSymbols = symbols.filter { it.validate() }.filterIsInstance<KSFunctionDeclaration>()

        if (validSymbols.iterator().hasNext()) {
            generateModule(validSymbols.toList())
        }

        return ret
    }

    private fun generateModule(functions: List<KSFunctionDeclaration>) {
        val sortedFunctions = functions.sortedBy { it.qualifiedName?.asString() ?: it.simpleName.asString() }
        val hash = sortedFunctions.joinToString { it.qualifiedName?.asString() ?: it.simpleName.asString() }.hashCode()
        val moduleName = "GeneratedRouteModule" + hash.toString().replace("-", "_")
        val packageName = "com.nelson.stockstar.generated"
        
        val registerFun = FunSpec.builder("register")
            .addModifiers(KModifier.OVERRIDE)
            .addStatement("val registry = %T", ClassName("com.nelson.stockstar.core.navigation", "RouteRegistry"))
        
        functions.forEach { func ->
            val annotation = func.annotations.find { it.shortName.asString() == "Destination" }!!
            val routeType = annotation.arguments.find { it.name?.asString() == "route" }?.value as KSType
            val routeClassName = routeType.toClassName()
            val funcClassName = ClassName(func.packageName.asString(), func.simpleName.asString())

            // We assume the function signature is (Navigator) or (Navigator, Route)
            // For simplicity in this generated code, we will use a fixed pattern:
            // RouteRegistry.register(Route::class) { route -> Function(LocalNavigator.current, route as Route) }
            // We need to check parameters to be precise, but let's try a best-effort generation.
            
            val hasRouteParam = func.parameters.any { it.type.resolve() == routeType }
            
            registerFun.addStatement("registry.register(%T::class) { route ->", routeClassName)
            
            if (hasRouteParam) {
                registerFun.addStatement("  %T(route as %T)", funcClassName, routeClassName)
            } else {
                registerFun.addStatement("  %T()", funcClassName)
            }
            registerFun.addStatement("}")
        }

        val typeSpec = TypeSpec.classBuilder(moduleName)
            .addSuperinterface(ClassName("com.nelson.stockstar.core.navigation", "RouteModule"))
            .addFunction(registerFun.build())
            .build()

        val fileSpec = FileSpec.builder(packageName, moduleName)
            .addType(typeSpec)
            .build()

        fileSpec.writeTo(codeGenerator, true)

        // Generate META-INF/services file
        val resourceFile = codeGenerator.createNewFile(
            com.google.devtools.ksp.processing.Dependencies(true, *functions.mapNotNull { it.containingFile }.toTypedArray()),
            "META-INF/services",
            "com.nelson.stockstar.core.navigation.RouteModule",
            ""
        )
        resourceFile.write((packageName + "." + moduleName).toByteArray())
        resourceFile.close()
    }
}
