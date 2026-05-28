package app.samuel.modularpamiibancodedadossqlite.View;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import app.samuel.modularpamiibancodedadossqlite.R;
import app.samuel.modularpamiibancodedadossqlite.api.AppUtil;
import app.samuel.modularpamiibancodedadossqlite.controller.ClienteController;
import app.samuel.modularpamiibancodedadossqlite.model.Cliente;

public class MainActivity extends AppCompatActivity {

    ClienteController clienteController;
    Cliente obj;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Log.d(AppUtil.TAG, "onCreate: App minha ideia Database");

        obj = new Cliente();

        obj.setNome("Samuel Fidelis");
        obj.setEmail("Samuel@gmail.com");

        clienteController = new ClienteController(getApplicationContext());

        if(ClienteController.incluir(obj)) {
            Toast.makeText(this, "Cliente incluido com sucesso!", Toast.LENGTH_SHORT).show();
        }else{
            Toast.makeText(this,"Erro ao incluir o cliente!", Toast.LENGTH_SHORT).show();
        }
    }
}