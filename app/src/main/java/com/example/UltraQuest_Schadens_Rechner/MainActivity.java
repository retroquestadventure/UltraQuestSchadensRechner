package com.example.UltraQuest_Schadens_Rechner;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Toast;

import com.example.UltraQuest_Schadens_Rechner.R;

/* loaded from: classes.dex */
public class MainActivity extends Activity implements AdapterView.OnItemSelectedListener {
    private static EditText M_FKEditText;
    private static EditText M_NKEditText;
    private static EditText M_NK_FK_EditText;
    private static EditText M_gegnerAnzahl;
    private static EditText M_gegnerErgEdit;
    private static EditText M_gegnerPlusWert;
    private static EditText M_wuerfel10Gegner;
    private static EditText M_wuerfel1Gegner;
    private static EditText M_wuerfel2Gegner;
    private static EditText M_wuerfel3Gegner;
    private static EditText M_wuerfel4Gegner;
    private static EditText M_wuerfel5Gegner;
    private static EditText M_wuerfel6Gegner;
    private static EditText M_wuerfel7Gegner;
    private static EditText M_wuerfel8Gegner;
    private static EditText M_wuerfel9Gegner;
    private static EditText M_wuerfelEdiitText1;
    private static EditText M_wuerfelEdiitText2;
    private static EditText M_wuerfelEdiitText3;
    private static EditText M_wuerfelEdiitText4;
    private static EditText M_wuerfelEdiitText5;
    private static EditText M_wuerfelEdiitText6;
    private static EditText M_wuerfelEerg;
    private static int ifaehigkeiten = 0;
    private static int ifaehigkeiten_2 = 0;
    private static int ifaehigkeiten2 = 0;
    private static int ifaehigkeiten2_2 = 0;
    private static int dropDownCounter1 = 0;
    private static int dropDownCounter2 = 0;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        EditText NKTextNumber = (EditText) findViewById(R.id.NK);
        EditText FKTextNumber = (EditText) findViewById(R.id.FK);
        EditText FK_NK_TextNumber = (EditText) findViewById(R.id.NK_FK);
        EditText wuerfelEdiitText1 = (EditText) findViewById(R.id.wuerfel1Edit);
        EditText wuerfelEdiitText2 = (EditText) findViewById(R.id.wuerfel2Edit);
        EditText wuerfelEdiitText3 = (EditText) findViewById(R.id.wuerfel3Edit);
        EditText wuerfelEdiitText4 = (EditText) findViewById(R.id.wuerfel4Edit);
        EditText wuerfelEdiitText5 = (EditText) findViewById(R.id.wurfel5Edit);
        EditText wuerfelEdiitText6 = (EditText) findViewById(R.id.wuerfel6Edit);
        EditText wuerfelGegnerText1 = (EditText) findViewById(R.id.wuerfel1Gegner);
        EditText wuerfelGegnerText2 = (EditText) findViewById(R.id.wuerfel2Gegner);
        EditText wuerfelGegnerText3 = (EditText) findViewById(R.id.wuerfel3Gegner);
        EditText wuerfelGegnerText4 = (EditText) findViewById(R.id.wuerfel4Gegner);
        EditText wuerfelGegnerText5 = (EditText) findViewById(R.id.wuerfel5Gegner);
        EditText wuerfelGegnerText6 = (EditText) findViewById(R.id.wuerfel6Gegner);
        EditText wuerfelGegnerText7 = (EditText) findViewById(R.id.wuerfel7Gegner);
        EditText wuerfelGegnerText8 = (EditText) findViewById(R.id.wuerfel8Gegner);
        EditText wuerfelGegnerText9 = (EditText) findViewById(R.id.wuerfel9Gegner);
        EditText wuerfelGegnerText10 = (EditText) findViewById(R.id.wuerfel10Gegner);
        EditText wuerfelEerg = (EditText) findViewById(R.id.wuerfelErgEdit);
        EditText gegnerPlusWert = (EditText) findViewById(R.id.gegnerPlusWert);
        EditText gegnerAnzahl = (EditText) findViewById(R.id.gegnerAnzahl);
        EditText gegnerErgEditText = (EditText) findViewById(R.id.gegnerErgEdit);
        M_NKEditText = NKTextNumber;
        M_FKEditText = FKTextNumber;
        M_NK_FK_EditText = FK_NK_TextNumber;
        M_wuerfelEdiitText1 = wuerfelEdiitText1;
        M_wuerfelEdiitText2 = wuerfelEdiitText2;
        M_wuerfelEdiitText3 = wuerfelEdiitText3;
        M_wuerfelEdiitText4 = wuerfelEdiitText4;
        M_wuerfelEdiitText5 = wuerfelEdiitText5;
        M_wuerfelEdiitText6 = wuerfelEdiitText6;
        M_wuerfel1Gegner = wuerfelGegnerText1;
        M_wuerfel2Gegner = wuerfelGegnerText2;
        M_wuerfel3Gegner = wuerfelGegnerText3;
        M_wuerfel4Gegner = wuerfelGegnerText4;
        M_wuerfel5Gegner = wuerfelGegnerText5;
        M_wuerfel6Gegner = wuerfelGegnerText6;
        M_wuerfel7Gegner = wuerfelGegnerText7;
        M_wuerfel8Gegner = wuerfelGegnerText8;
        M_wuerfel9Gegner = wuerfelGegnerText9;
        M_wuerfel10Gegner = wuerfelGegnerText10;
        M_wuerfelEerg = wuerfelEerg;
        M_gegnerPlusWert = gegnerPlusWert;
        M_gegnerAnzahl = gegnerAnzahl;
        M_gegnerErgEdit = gegnerErgEditText;
        gegnerErgEditText.setFocusable(false);
        EditText NKTextNumber2 = M_gegnerErgEdit;
        NKTextNumber2.setClickable(false);
        M_wuerfelEerg.setFocusable(false);
        M_wuerfelEerg.setClickable(false);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        String sSelected = parent.getItemAtPosition(position).toString();
        Toast.makeText(this, sSelected, Toast.LENGTH_SHORT).show();
        if (sSelected.equals("Rundumschlag")) {
            Faehigkeiten faehigkeiten = Faehigkeiten.RUNDUMSCHLAG;
            ifaehigkeiten = faehigkeiten.rundumschlag;
            int i = dropDownCounter1 + 1;
            dropDownCounter1 = i;
            if (i >= 2) {
                ifaehigkeiten_2 = faehigkeiten.rundumschlag;
            }
        }
        if (sSelected.equals("Sturmangriff")) {
            Faehigkeiten faehigkeiten2 = Faehigkeiten.STRUMANGRIFF;
            ifaehigkeiten2 = faehigkeiten2.sturmangriff;
            int i2 = dropDownCounter2 + 1;
            dropDownCounter2 = i2;
            if (i2 >= 2) {
                ifaehigkeiten2_2 = faehigkeiten2.sturmangriff;
            }
        }
        if (sSelected.equals("-") && dropDownCounter1 == 1) {
            ifaehigkeiten = 0;
        }
        if (sSelected.equals("-") && dropDownCounter1 == 2) {
            ifaehigkeiten_2 = 0;
        }
        if (sSelected.equals("-") && dropDownCounter2 == 1) {
            ifaehigkeiten2 = 0;
        }
        if (sSelected.equals("-") && dropDownCounter2 == 1) {
            ifaehigkeiten2_2 = 0;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> parent) {
    }

    private void doMySearch(String query) {
    }

    public void faehigkeitenSuchen(View view) {
    }

    /* renamed from: SpielerWerteLöschen, reason: contains not printable characters */
    public void SpielerWerteLschen(View view) {
        M_wuerfelEdiitText1.setText("");
        M_wuerfelEdiitText2.setText("");
        M_wuerfelEdiitText3.setText("");
        M_wuerfelEdiitText4.setText("");
        M_wuerfelEdiitText5.setText("");
        M_wuerfelEdiitText6.setText("");
        M_wuerfelEerg.setText("");
        M_gegnerErgEdit.setText("");
    }

    /* renamed from: GegnerWerteLöschen, reason: contains not printable characters */
    public void GegnerWerteLschen(View view) {
        M_wuerfel1Gegner.setText("");
        M_wuerfel2Gegner.setText("");
        M_wuerfel3Gegner.setText("");
        M_wuerfel4Gegner.setText("");
        M_wuerfel5Gegner.setText("");
        M_wuerfel6Gegner.setText("");
        M_wuerfel7Gegner.setText("");
        M_wuerfel8Gegner.setText("");
        M_wuerfel9Gegner.setText("");
        M_wuerfel10Gegner.setText("");
        M_wuerfelEerg.setText("");
        M_gegnerErgEdit.setText("");
    }

    public void gegnerAnzahl(View view) {
        ArrayAdapter<CharSequence> adapter;
        ArrayAdapter<CharSequence> adapter2;
        EditText gegnerAnzahlEdit = (EditText) findViewById(R.id.gegnerAnzahl);
        if (gegnerAnzahlEdit.getText().toString().equals("") || Integer.valueOf(gegnerAnzahlEdit.getText().toString()).intValue() == 0) {
            AlertDialog.Builder dlgAlert = new AlertDialog.Builder(this);
            dlgAlert.setMessage("Bitte Gegner Anzahl Eingeben!!!!");
            dlgAlert.setPositiveButton("OK", (DialogInterface.OnClickListener) null);
            dlgAlert.setCancelable(true);
            dlgAlert.create().show();
            dlgAlert.setPositiveButton("Ok", new DialogInterface.OnClickListener() { // from class: com.example.UltraQuest_Schadens_Rechner.MainActivity.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                }
            });
            return;
        }
        M_NKEditText.setEnabled(true);
        M_FKEditText.setEnabled(true);
        M_NK_FK_EditText.setEnabled(true);
        M_wuerfelEdiitText1.setEnabled(true);
        M_wuerfelEdiitText2.setEnabled(true);
        M_wuerfelEdiitText3.setEnabled(true);
        M_wuerfelEdiitText4.setEnabled(true);
        M_wuerfelEdiitText5.setEnabled(true);
        M_wuerfelEdiitText6.setEnabled(true);
        M_wuerfel1Gegner.setEnabled(true);
        M_wuerfel2Gegner.setEnabled(true);
        M_wuerfel3Gegner.setEnabled(true);
        M_wuerfel4Gegner.setEnabled(true);
        M_wuerfel5Gegner.setEnabled(true);
        M_wuerfel6Gegner.setEnabled(true);
        M_wuerfel7Gegner.setEnabled(true);
        M_wuerfel8Gegner.setEnabled(true);
        M_wuerfel9Gegner.setEnabled(true);
        M_wuerfel10Gegner.setEnabled(true);
        M_wuerfelEerg.setEnabled(true);
        M_gegnerPlusWert.setEnabled(true);
        M_wuerfelEerg.setFocusable(false);
        Button ergButton = (Button) findViewById(R.id.button2);
        ergButton.setEnabled(true);
        ergButton.setClickable(true);
        if (Integer.valueOf(gegnerAnzahlEdit.getText().toString()).intValue() <= 3) {
            adapter = ArrayAdapter.createFromResource(this, R.array.faehigkeiten2, android.R.layout.simple_spinner_item);
            adapter2 = ArrayAdapter.createFromResource(this, R.array.faehigkeiten2, android.R.layout.simple_spinner_item);
        } else {
            adapter = ArrayAdapter.createFromResource(this, R.array.faehigkeiten, android.R.layout.simple_spinner_item);
            adapter2 = ArrayAdapter.createFromResource(this, R.array.faehigkeiten, android.R.layout.simple_spinner_item);
        }
        Spinner spinner = (Spinner) findViewById(R.id.faehigkeitenList);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter((SpinnerAdapter) adapter);
        spinner.setOnItemSelectedListener(this);
        Spinner spinner2 = (Spinner) findViewById(R.id.faehigkeitenList2);
        adapter2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner2.setAdapter((SpinnerAdapter) adapter2);
        spinner2.setOnItemSelectedListener(this);
    }

    public void sendMessage(View view) {
        EditText gegnerAnzahlEdit = (EditText) findViewById(R.id.gegnerAnzahl);
        if (!gegnerAnzahlEdit.getText().toString().equals("") && Integer.valueOf(gegnerAnzahlEdit.getText().toString()).intValue() != 0) {
            if (M_gegnerPlusWert.getText().toString().equals("")) {
                M_gegnerPlusWert.setText("0");
            }
            String NK = M_NKEditText.getText().toString();
            if (NK.equals("")) {
                M_NKEditText.setText("0");
            }
            if (M_FKEditText.getText().toString().equals("")) {
                M_FKEditText.setText("0");
            }
            if (M_NK_FK_EditText.getText().toString().equals("")) {
                M_NK_FK_EditText.setText("0");
            }
            if (M_wuerfelEdiitText1.getText().toString().equals("")) {
                M_wuerfelEdiitText1.setText("0");
            }
            if (M_wuerfelEdiitText2.getText().toString().equals("")) {
                M_wuerfelEdiitText2.setText("0");
            }
            if (M_wuerfelEdiitText3.getText().toString().equals("")) {
                M_wuerfelEdiitText3.setText("0");
            }
            if (M_wuerfelEdiitText4.getText().toString().equals("")) {
                M_wuerfelEdiitText4.setText("0");
            }
            if (M_wuerfelEdiitText5.getText().toString().equals("")) {
                M_wuerfelEdiitText5.setText("0");
            }
            if (M_wuerfelEdiitText6.getText().toString().equals("")) {
                M_wuerfelEdiitText6.setText("0");
            }
            if (M_wuerfel1Gegner.getText().toString().equals("")) {
                M_wuerfel1Gegner.setText("0");
            }
            if (M_wuerfel2Gegner.getText().toString().equals("")) {
                M_wuerfel2Gegner.setText("0");
            }
            if (M_wuerfel3Gegner.getText().toString().equals("")) {
                M_wuerfel3Gegner.setText("0");
            }
            if (M_wuerfel4Gegner.getText().toString().equals("")) {
                M_wuerfel4Gegner.setText("0");
            }
            if (M_wuerfel5Gegner.getText().toString().equals("")) {
                M_wuerfel5Gegner.setText("0");
            }
            if (M_wuerfel6Gegner.getText().toString().equals("")) {
                M_wuerfel6Gegner.setText("0");
            }
            if (M_wuerfel7Gegner.getText().toString().equals("")) {
                M_wuerfel7Gegner.setText("0");
            }
            if (M_wuerfel8Gegner.getText().toString().equals("")) {
                M_wuerfel8Gegner.setText("0");
            }
            if (M_wuerfel9Gegner.getText().toString().equals("")) {
                M_wuerfel9Gegner.setText("0");
            }
            if (M_wuerfel10Gegner.getText().toString().equals("")) {
                M_wuerfel10Gegner.setText("0");
            }

            Spinner spinner = (Spinner) findViewById(R.id.faehigkeitenList);
            String ausgewählt = spinner.getSelectedItem().toString();
            if (ausgewählt.equals("-")) {
                ifaehigkeiten  = 0;
                ifaehigkeiten2 = 0;
            }


            Spinner spinner2 = (Spinner) findViewById(R.id.faehigkeitenList2);
            String ausgewählt2 = spinner2.getSelectedItem().toString();
            if (ausgewählt2.equals("-")) {
                ifaehigkeiten_2 = 0;
                ifaehigkeiten2_2 = 0;
            }

            /// //ifaehigkeiten +ifaehigkeiten_2


            if(ausgewählt2.equals("Rundumschlag")){
                ifaehigkeiten_2 = 1;
            }
            if(ausgewählt2.equals("Sturmangriff")){
                ifaehigkeiten_2 = 1;
            }

            if(ausgewählt.equals("Rundumschlag")){
                ifaehigkeiten = 1;
            }
            if(ausgewählt.equals("Sturmangriff")){
                ifaehigkeiten = 1;
            }

            int erg = Integer.valueOf(M_wuerfelEdiitText1.getText().toString()).intValue() + Integer.valueOf(M_wuerfelEdiitText2.getText().toString()).intValue() + Integer.valueOf(M_wuerfelEdiitText3.getText().toString()).intValue() + Integer.valueOf(M_wuerfelEdiitText4.getText().toString()).intValue() + Integer.valueOf(M_wuerfelEdiitText5.getText().toString()).intValue() + Integer.valueOf(M_wuerfelEdiitText6.getText().toString()).intValue() + ifaehigkeiten +ifaehigkeiten_2 + Integer.valueOf(M_NKEditText.getText().toString()).intValue() + Integer.valueOf(M_FKEditText.getText().toString()).intValue() + Integer.valueOf(M_NK_FK_EditText.getText().toString()).intValue();
            M_wuerfelEerg.setText(String.valueOf(erg));
            String gegnerPlusWertString = M_gegnerPlusWert.getText().toString();
            if (gegnerPlusWertString.equals("")) {
                M_NKEditText.setText("0");
            }
            int gegnerErg = Integer.valueOf(M_wuerfel1Gegner.getText().toString()).intValue() + Integer.valueOf(M_wuerfel2Gegner.getText().toString()).intValue() + Integer.valueOf(M_wuerfel3Gegner.getText().toString()).intValue() + Integer.valueOf(M_wuerfel4Gegner.getText().toString()).intValue() + Integer.valueOf(M_wuerfel5Gegner.getText().toString()).intValue() + Integer.valueOf(M_wuerfel6Gegner.getText().toString()).intValue() + Integer.valueOf(M_wuerfel7Gegner.getText().toString()).intValue() + Integer.valueOf(M_wuerfel8Gegner.getText().toString()).intValue() + Integer.valueOf(M_wuerfel9Gegner.getText().toString()).intValue() + Integer.valueOf(M_wuerfel10Gegner.getText().toString()).intValue() + Integer.valueOf(M_gegnerPlusWert.getText().toString()).intValue();
            M_gegnerErgEdit.setText(String.valueOf(gegnerErg));
        }
    }

    public void ClearALL(View view) {
        M_NKEditText.setText("");
        M_FKEditText.setText("");
        M_NK_FK_EditText.setText("");
        M_wuerfelEdiitText1.setText("");
        M_wuerfelEdiitText2.setText("");
        M_wuerfelEdiitText3.setText("");
        M_wuerfelEdiitText4.setText("");
        M_wuerfelEdiitText5.setText("");
        M_wuerfelEdiitText6.setText("");
        M_wuerfel1Gegner.setText("");
        M_wuerfel2Gegner.setText("");
        M_wuerfel3Gegner.setText("");
        M_wuerfel4Gegner.setText("");
        M_wuerfel5Gegner.setText("");
        M_wuerfel6Gegner.setText("");
        M_wuerfel7Gegner.setText("");
        M_wuerfel8Gegner.setText("");
        M_wuerfel9Gegner.setText("");
        M_wuerfel10Gegner.setText("");
        M_wuerfelEerg.setText("");
        M_gegnerPlusWert.setText("");
        M_gegnerAnzahl.setText("");
        M_gegnerErgEdit.setText("");
    }
}