
package campalans.m8.customview2025

import android.content.Context
import android.text.Editable
import android.text.TextWatcher
import android.util.AttributeSet
import android.view.View
import android.widget.EditText
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.core.content.ContextCompat

class DniValidatorView(context: Context, attrs: AttributeSet) :
    RelativeLayout(context, attrs), TextWatcher {

    var successColor: Int
    var errorColor: Int

    lateinit var tvDniError: TextView
    lateinit var etDni: EditText

    init {
        inflate(context, R.layout.dni_validator, this)

        tvDniError = findViewById(R.id.tvDniError)
        etDni = findViewById(R.id.etDni)

        val attributes = context.obtainStyledAttributes(
            attrs, R.styleable.DniValidator
        )

        tvDniError.text = attributes.getString(
            R.styleable.DniValidator_textError
        )

        errorColor = attributes.getColor(
            R.styleable.DniValidator_underlineErrorColor,
            ContextCompat.getColor(context, R.color.red)
        )

        successColor = attributes.getColor(
            R.styleable.DniValidator_underlineSuccessColor,
            ContextCompat.getColor(context, R.color.green)
        )

        attributes.recycle()

        etDni.addTextChangedListener(this)
    }

    override fun afterTextChanged(s: Editable?) {
    }

    override fun beforeTextChanged(
        s: CharSequence?,
        start: Int,
        count: Int,
        after: Int
    ) {
    }

    override fun onTextChanged(
        s: CharSequence?,
        start: Int,
        before: Int,
        count: Int
    ) {

        if (s.isNullOrEmpty()) {
            tvDniError.visibility = View.INVISIBLE
            return
        }

        val letters = "TRWAGMYFPDXBNJZSQVHLCKE"

        var valid = false

        if (s.toString().matches(Regex("[0-9]{8}[A-Za-z]"))) {
            val number = s.toString().substring(0, 8).toInt()
            val letter = s.toString().last().uppercase()

            if (letters[number % 23].toString() == letter) {
                valid = true
            }
        }

        if (valid) {
            tvDniError.visibility = View.INVISIBLE
            etDni.background.setTint(successColor)
        } else {
            tvDniError.visibility = View.VISIBLE
            etDni.background.setTint(errorColor)
        }
    }
}
