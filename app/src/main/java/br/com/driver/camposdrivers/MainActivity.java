package br.com.driver.camposdrivers;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    private EditText inputBirthYear, inputEventYear;
    private Button btnCalculateAge, btnResetAgeMark;
    private CardView resultCardAgeMark;
    private TextView textAgeMarkResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputBirthYear = findViewById(R.id.inputBirthYear);
        inputEventYear = findViewById(R.id.inputEventYear);
        btnCalculateAge = findViewById(R.id.btnCalculateAge);
        btnResetAgeMark = findViewById(R.id.btnResetAgeMark);
        resultCardAgeMark = findViewById(R.id.resultCardAgeMark);
        textAgeMarkResult = findViewById(R.id.textAgeMarkResult);

        btnCalculateAge.setOnClickListener(v -> {
            String birthStr = inputBirthYear.getText().toString().trim();
            String eventStr = inputEventYear.getText().toString().trim();

            if (TextUtils.isEmpty(birthStr)) {
                inputBirthYear.setError("Enter your birth year");
                return;
            }
            if (TextUtils.isEmpty(eventStr)) {
                inputEventYear.setError("Enter the event year");
                return;
            }

            int birthYear, eventYear;
            try {
                birthYear = Integer.parseInt(birthStr);
                eventYear = Integer.parseInt(eventStr);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Please enter valid years", Toast.LENGTH_SHORT).show();
                return;
            }

            if (eventYear < birthYear) {
                Toast.makeText(this, "Event year must be after birth year", Toast.LENGTH_SHORT).show();
                return;
            }

            int age = eventYear - birthYear;
            textAgeMarkResult.setText("You were " + age + " years old at that time.");
            resultCardAgeMark.setVisibility(View.VISIBLE);
        });

        btnResetAgeMark.setOnClickListener(v -> {
            inputBirthYear.setText("");
            inputEventYear.setText("");
            resultCardAgeMark.setVisibility(View.GONE);
        });
    }
}