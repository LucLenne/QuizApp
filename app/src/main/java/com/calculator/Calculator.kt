package com.calculator
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class Calculator
{
    val parsing = Parsing()

    var calcul by mutableStateOf("")
        private set

    fun AddChar(char : String)
    {
        calcul += char
    }

    fun AddPoint()
    {
        if(calcul.lastOrNull() == null || calcul.last().digitToIntOrNull() == null)
            calcul += ("0.")
        else
            calcul +="."
    }

    fun AddQuote()
    {
        if(calcul.last() == '(')
        {
            calcul += "("
            return
        }
        var open = 0
        var close = 0
        for(char in calcul)
        {
            if(char == '(')
                open +=1
            if(char == ')')
                close +=1
        }
        if(open == close)
            calcul +="("
        else if(open > close)
            calcul +=")"
        else
            print("Error")
    }

    fun ClearCalcul()
    {
        calcul = ""
    }

    fun DeleteLastChar()
    {
        calcul = calcul.dropLast(1)
    }

    fun ResolveCalcul()
    {
        val result = parsing.ResolveExpression(calcul)
        if (result.last() == '0') calcul =  result.removeRange(result.length-2,result.length) else calcul = result
    }

    @Composable
    fun CalculatorInterface()
    {
        Column()
        {
            PrintCalcul(Modifier.weight(0.5f))
            Pad(Modifier.weight(0.5f),Modifier.fillMaxSize(),Modifier.fillMaxSize())
        }
    }

    @Composable
    fun PrintCalcul(modifier : Modifier = Modifier)
    {
        Box(modifier.fillMaxSize().padding(30.dp), contentAlignment = Alignment.CenterEnd)
        {
            Text(calcul, maxLines = 1, autoSize = TextAutoSize.StepBased(40.sp,40.sp) )
        }
    }

    @Composable
    fun CalculText(modifier : Modifier = Modifier,text : String = "")
    {
        Text(text,modifier, autoSize = TextAutoSize.StepBased(10.sp,30.sp), color = Color.Black )
    }

    @Composable
    fun CalculButton(onClick : ()-> Unit, modifier : Modifier = Modifier, text : String = "")
    {
        TextButton(onClick = onClick,modifier){CalculText(text = text)}
    }

    @Composable
    fun Pad(modifier : Modifier, modifierRow : Modifier = Modifier, modifierButton : Modifier = Modifier)
    {
        Column(modifier)
        {
            Row(modifierRow.weight(1f))
            {
                CalculButton(onClick = { ClearCalcul() },modifierButton.weight(1f),"C")
                CalculButton(onClick = { DeleteLastChar() },modifierButton.weight(1f),"<-")
                CalculButton(onClick = { AddChar("%") },modifierButton.weight(1f),"%")
                CalculButton(onClick = { AddChar("/") },modifierButton.weight(1f),"/")
            }
            Row(modifierRow.weight(1f))
            {
                CalculButton(onClick = { AddChar("7") },modifierButton.weight(1f),"7")
                CalculButton(onClick = { AddChar("8") },modifierButton.weight(1f),"8")
                CalculButton(onClick = { AddChar("9") },modifierButton.weight(1f),"9")
                CalculButton(onClick = { AddChar("*") },modifierButton.weight(1f),"*")
            }
            Row(modifierRow.weight(1f))
            {
                CalculButton(onClick = { AddChar("4") },modifierButton.weight(1f),"4")
                CalculButton(onClick = { AddChar("5") },modifierButton.weight(1f),"5")
                CalculButton(onClick = { AddChar("6") },modifierButton.weight(1f),"6")
                CalculButton(onClick = { AddChar("-") },modifierButton.weight(1f),"-")
            }
            Row(modifierRow.weight(1f))
            {

                CalculButton(onClick = { AddChar("1") },modifierButton.weight(1f),"1")
                CalculButton(onClick = { AddChar("2") },modifierButton.weight(1f),"2")
                CalculButton(onClick = { AddChar("3") },modifierButton.weight(1f),"3")
                CalculButton(onClick = { AddChar("+") },modifierButton.weight(1f),"+")
            }
            Row(modifierRow.weight(1f))
            {
                CalculButton(onClick = { AddQuote() },modifierButton.weight(1f),"()")
                CalculButton(onClick = { AddChar("0") },modifierButton.weight(1f),"0")
                CalculButton(onClick = { AddPoint() },modifierButton.weight(1f),".")
                CalculButton(onClick = { ResolveCalcul() },modifierButton.weight(1f),"=")

            }
        }
    }
}