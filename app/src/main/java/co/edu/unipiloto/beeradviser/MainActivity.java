package co.edu.unipiloto.beeradviser;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerCategory;
    private TextView textServices;
    private final EducationExpert expert = new EducationExpert();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();

        Button button = findViewById(R.id.buttonFindBeer);
        button.setOnClickListener(v -> showServices());

    }

    private void initializeViews(){

        spinnerCategory = findViewById(R.id.spinnerColor);
        textServices = findViewById(R.id.textBrands);

    }
    /**
     * Obtiene la categoría seleccionada y muestra
     * los servicios correspondientes en pantalla.
     */
    private void showServices(){

        String category = spinnerCategory.getSelectedItem().toString();

        List<String> services = expert.getServices(category);
        StringBuilder result = new StringBuilder();

        result.append(" ")
                .append(category)
                .append("\n\n");

        for(String service : services){
            result.append("* ")
                    .append(service)
                    .append("\n");
        }

        textServices.setText(result.toString());
    }
}