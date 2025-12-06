package com.example.calcege;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.AsyncTask;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;


public class MainActivity extends AppCompatActivity {
    Button resultButton;
    TextView errorText;
    EditText TextMath, TextRus, TextChemistry, TextPhysics, TextSocial, TextIt, TextForeign;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        resultButton = findViewById(R.id.resultButton);

        TextMath = findViewById(R.id.TextMath);
        TextRus = findViewById(R.id.TextRus);
        TextIt = findViewById(R.id.TextIt);
        TextChemistry = findViewById(R.id.TextChemistry);
        TextSocial = findViewById(R.id.TextSocial);
        TextPhysics = findViewById(R.id.TextPhysics);
        TextForeign = findViewById(R.id.TextForeign);

        errorText = findViewById(R.id.errorText);

        resultButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final String mathValue = TextMath.getText().toString();
                final String rusValue = TextRus.getText().toString();
                final String itValue = TextIt.getText().toString();
                final String chemistryValue = TextChemistry.getText().toString();
                final String socialValue = TextSocial.getText().toString();
                final String physicsValue = TextPhysics.getText().toString();
                final String foreignValue = TextForeign.getText().toString();

                if ((!mathValue.isEmpty() &&
                        !rusValue.isEmpty() &&
                        !itValue.isEmpty() &&
                        !chemistryValue.isEmpty() &&
                        !socialValue.isEmpty() &&
                        !physicsValue.isEmpty() &&
                        !foreignValue.isEmpty()
                ) && (Integer.parseInt(mathValue) > 0 && Integer.parseInt(mathValue) <= 100 &&
                        Integer.parseInt(rusValue) > 0 && Integer.parseInt(rusValue) <= 100 &&
                        Integer.parseInt(itValue) >= 0 && Integer.parseInt(itValue) <= 100 &&
                        Integer.parseInt(chemistryValue) >= 0 && Integer.parseInt(chemistryValue) <= 100 &&
                        Integer.parseInt(socialValue) >= 0 && Integer.parseInt(socialValue) <= 100 &&
                        Integer.parseInt(physicsValue) >= 0 && Integer.parseInt(physicsValue) <= 100 &&
                        Integer.parseInt(foreignValue) >= 0 && Integer.parseInt(foreignValue) <= 100

                )) {
                    OkHttpHandler handler = new OkHttpHandler(
                            mathValue,
                            rusValue,
                            itValue,
                            chemistryValue,
                            socialValue,
                            physicsValue,
                            foreignValue);
                    handler.execute();
                } else {
                    errorText.setVisibility(View.VISIBLE);
                }
            }
        });
    }

    public class OkHttpHandler extends AsyncTask<Void, Void, List<DirectionItem>> {
        private final String mathValue;
        private final String rusValue;
        private final String itValue;
        private final String chemistryValue;
        private final String socialValue;
        private final String physicsValue;
        private final String foreignValue;

        public OkHttpHandler(String mathValue, String rusValue, String itValue, String chemistryValue, String socialValue, String physicsValue, String foreignValue) {
            this.mathValue = mathValue;
            this.rusValue = rusValue;
            this.itValue = itValue;
            this.chemistryValue = chemistryValue;
            this.socialValue = socialValue;
            this.physicsValue = physicsValue;
            this.foreignValue = foreignValue;
        }

        @Override
        protected List<DirectionItem> doInBackground(Void... voids) {
            Request.Builder builder = new Request.Builder();

            MediaType JSON = MediaType.get("application/json; charset=utf-8");
            String req = "{\"math\":%s,\"inform\":%s,\"social\":%s,\"rus\":%s,\"chemistry\":%s,\"physics\":%s,\"eng\":%s,\"geo\":0}";
            String jsonRequest = String.format(req, mathValue, itValue, socialValue, rusValue, chemistryValue, physicsValue, foreignValue);
            RequestBody body = RequestBody.create(jsonRequest, JSON);

            Request request = builder.url("https://nti.urfu.ru/ege-calc/json").post(body).build();
            OkHttpClient client = new OkHttpClient().newBuilder().build();

            try {
                Response response = client.newCall(request).execute();
                System.out.println(response);
                if (!response.isSuccessful()) {
                    return null;
                }
                String responseBody = response.body().string();
                System.out.println(responseBody);
                JSONArray jsonArray = new JSONArray(responseBody);

                List<DirectionItem> itemList = new ArrayList<>();
                for (int i = 0; i < jsonArray.length(); i++) {
                    JSONObject item = jsonArray.getJSONObject(i);
                    String direction_name = item.getString("specialty_name");

                    int math_score = item.getInt("math_point");
                    int rus_score = item.getInt("rus_point");
                    int it_score = item.getInt("itk_point");
                    int chemistry_score = item.getInt("chem_point");
                    int social_score = item.getInt("soc_point");
                    int physics_score = item.getInt("phys_point");
                    int foreign_score = item.getInt("en_point");

                    itemList.add(new DirectionItem(direction_name, math_score, rus_score, it_score, chemistry_score, social_score, physics_score, foreign_score));
                }

                return itemList;

            } catch (IOException | JSONException e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override
        protected void onPostExecute(List<DirectionItem> items) {
            super.onPostExecute(items);
            if (items != null) {
                Intent intent = new Intent(MainActivity.this, ResultEGE.class);
                intent.putParcelableArrayListExtra("items", (ArrayList<DirectionItem>) items);
                startActivity(intent);
            }
        }
    }
}
