package com.example.mycalculator

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    var tvInput: TextView?=null
    var lastNumeric: Boolean=false
    var lastDot: Boolean=false
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        tvInput=findViewById(R.id.tvInput)

    }
    fun btnClicked(view: View) {
               tvInput?.append((view as Button).text)
        lastNumeric=true
        lastDot=false
    }

    fun onClear(view: View){
        tvInput?.text=""
    }

    fun onDecimalPoint(view: View){
        if (lastNumeric && !lastDot){
            tvInput?.append(".")
            lastNumeric=false
            lastDot=true
        }
    }



    fun onOperator(view: View){
        tvInput?.text?.let{
            if(lastNumeric && !isOpratorAdded(it.toString())){
                tvInput?.append((view as Button).text)
                lastNumeric=false
                lastDot=false
            }
        }

    }

    private fun isOpratorAdded(value : String): Boolean{
        return if(value.startsWith("-")){
            false
        }else{
            value.contains("/")|| value.contains("*")
                    || value.contains("+")
                    || value.contains("-")
        }
    }

    fun onEqual(view: View){
        if(lastNumeric ){
             var tvValue = tvInput?.text.toString()
            var prefix=""
            try {
                if (tvValue.startsWith("-")){
                    prefix="-"
                    tvValue=tvValue.substring(1)
                }
               if (tvValue.contains("-")){
                   val splitValue = tvValue.split("-")
                   var one = splitValue[0]
                   var two =splitValue[1]
                   if (prefix.isNotEmpty()){
                       one=prefix+one
                   }
                   /*var result = one.toDouble()-two.toDouble()
                   tvInput?.text=result.toString()*/
                   tvInput?.text=removeZeroAfterDot((one.toDouble()- two.toDouble()).toString())
               }else if (tvValue.contains("+")){
                   val splitValue = tvValue.split("+")
                   var one = splitValue[0]
                   var two =splitValue[1]
                   if (prefix.isNotEmpty()){
                       one=prefix+one
                   }
                   /*var result = one.toDouble()+two.toDouble()
                   tvInput?.text=result.toString()*/
                   tvInput?.text=removeZeroAfterDot((one.toDouble()+ two.toDouble()).toString())
               }else if (tvValue.contains("*")){
                   val splitValue = tvValue.split("*")
                   var one = splitValue[0]
                   var two =splitValue[1]
                   if (prefix.isNotEmpty()){
                       one=prefix+one
                   }
                   /*var result = one.toDouble()* two.toDouble()
                   tvInput?.text=result.toString()*/
                   tvInput?.text=removeZeroAfterDot((one.toDouble()* two.toDouble()).toString())
               }else if (tvValue.contains("/")){
                   val splitValue = tvValue.split("/")
                   var one = splitValue[0]
                   var two =splitValue[1]
                   if (prefix.isNotEmpty()){
                       one=prefix+one
                   }
                   /*var result = one.toDouble()* two.toDouble()
                   tvInput?.text=result.toString()*/
                   tvInput?.text=removeZeroAfterDot((one.toDouble()/ two.toDouble()).toString())

               }

            }catch (e: ArithmeticException){
                  e.printStackTrace()
            }
        }

    }

    private fun removeZeroAfterDot(Result: String): String{
          var value = Result
        if(Result.contains("0"))
            value = Result.substring(0,Result.length-2)
        return value
    }
}


