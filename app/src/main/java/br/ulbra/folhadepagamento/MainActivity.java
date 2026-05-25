package br.ulbra.folhadepagamento;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText edtNome;
    EditText edtSalario;
    EditText edtFilhos;

    RadioButton radioMasculino;
    RadioButton radioFeminino;

    TextView txtNome;
    TextView txtInss;
    TextView txtIr;
    TextView txtLiquido;

    Button btnCalcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNome = findViewById(R.id.edtNome);
        edtSalario = findViewById(R.id.edtSalario);
        edtFilhos = findViewById(R.id.edtFilhos);

        radioMasculino = findViewById(R.id.radioMasculino);
        radioFeminino = findViewById(R.id.radioFeminino);

        txtNome = findViewById(R.id.txtNome);
        txtInss = findViewById(R.id.txtInss);
        txtIr = findViewById(R.id.txtIr);
        txtLiquido = findViewById(R.id.txtLiquido);

        btnCalcular = findViewById(R.id.btnCalcular);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calcular();
            }
        });
    }

    public void calcular() {

        try {

            String nome = edtNome.getText().toString();
            double salario = Double.parseDouble(edtSalario.getText().toString());
            int filhos = Integer.parseInt(edtFilhos.getText().toString());

            if (nome.equals("") || salario < 0 || filhos < 0) {
                Toast.makeText(this, "Preencha corretamente", Toast.LENGTH_SHORT).show();
                return;
            }

            double inss = 0;

            if (salario <= 1212.00) {
                inss = salario * 0.075;
            } else if (salario <= 2427.35) {
                inss = salario * 0.09;
            } else if (salario <= 3641.03) {
                inss = salario * 0.12;
            } else {
                inss = salario * 0.14;
            }

            double ir = 0;

            if (salario <= 1903.98) {
                ir = 0;
            } else if (salario <= 2826.65) {
                ir = salario * 0.075;
            } else if (salario <= 3751.05) {
                ir = salario * 0.15;
            } else {
                ir = salario * 0.225;
            }

            double salarioFamilia = 0;

            if (salario <= 1212.00) {
                salarioFamilia = filhos * 56.47;
            }

            double salarioLiquido = salario - (inss + ir) + salarioFamilia;

            String tratamento;

            if (radioMasculino.isChecked()) {
                tratamento = "Sr. ";
            } else {
                tratamento = "Sra. ";
            }

            txtNome.setText(tratamento + nome);
            txtInss.setText("INSS R$ " + String.format("%.2f", inss));
            txtIr.setText("IR R$ " + String.format("%.2f", ir));
            txtLiquido.setText("Salário Líquido R$ " + String.format("%.2f", salarioLiquido));

        } catch (Exception e) {
            Toast.makeText(this, "Digite valores válidos", Toast.LENGTH_SHORT).show();
        }
    }
}