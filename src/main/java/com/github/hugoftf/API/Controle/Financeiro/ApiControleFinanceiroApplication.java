package com.github.hugoftf.API.Controle.Financeiro;

import com.github.hugoftf.API.Controle.Financeiro.model.Role;
import com.github.hugoftf.API.Controle.Financeiro.model.User;
import com.github.hugoftf.API.Controle.Financeiro.service.UserService;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jdk.jfr.Enabled;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.security.Key;
import java.util.Base64;


@SpringBootApplication
public class ApiControleFinanceiroApplication {



	public static void main(String[] args) {
		SpringApplication.run(ApiControleFinanceiroApplication.class, args);
		
	}

}
