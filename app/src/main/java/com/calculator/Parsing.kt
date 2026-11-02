package com.calculator

class Parsing
{
    var index = 0
    var equation = ""

    fun ResolveExpression(calcul: String): String
    {
        if (calcul.isEmpty()) return "0"
        if (calcul.isFloat()) return calcul

        equation = calcul
        return ParseTerm().toString()
    }

    fun ParseTerm(): Float
    {
        var accumulator = ParseFactor()

        while (index < equation.length && equation[index].isAbacus())
        {
            val signe = equation[index++]
            val temp = ParseFactor()
            when (signe)
            {
                '+' -> accumulator += temp
                '-' -> accumulator -= temp
            }
        }
        return accumulator
    }

    fun ParseFactor(): Float
    {
        var accumulator = ParseQuote()

        while (index < equation.length && equation[index].isScalar())
        {
            val signe = equation[index++]
            val temp = ParseQuote()
            when (signe)
            {
                '*' -> accumulator *= temp
                '/' -> accumulator /= temp
                '%' -> accumulator %= temp
            }
        }
        return accumulator
    }

    fun ParseQuote(): Float
    {
        if (index < equation.length && equation[index] == '(')
        {
            index++
            val result = ParseTerm()
            if (index < equation.length && equation[index] == ')') index++
            return result
        }

        return GetNextNumber()
    }

    fun GetNextNumber(): Float
    {
        val firstIndex = index

        while (index < equation.length && (equation[index].isDigit() || equation[index] == '.')) index++

        val numberStr = equation.substring(firstIndex, index)
        return numberStr.toFloatOrNull() ?: 0f
    }
}

val OPERATORS = setOf('+', '-', '*', '/', '%')
val SCALAR = setOf('*', '/')
val ABACUS = setOf('+', '-')

fun Char.isOperator(): Boolean = this in OPERATORS
fun Char.isScalar(): Boolean = this in SCALAR
fun Char.isAbacus(): Boolean = this in ABACUS
fun String.isFloat(): Boolean = toFloatOrNull() != null