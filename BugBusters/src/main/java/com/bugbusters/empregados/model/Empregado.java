package com.bugbusters.empregados.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "TB_EMPREGADO")
public class Empregado {
	
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @NotBlank(message = "O nome é obrigatório")
	    @Column(nullable = false)
	    private String nome;

	    @Email(message = "E-mail inválido")
	    @NotBlank(message = "O e-mail é obrigatório")
	    @Column(nullable = false, unique = true)
	    private String email;

	    @NotBlank(message = "O cargo é obrigatório")
	    @Column(nullable = false)
	    private String cargo;

	    @NotNull(message = "O salário é obrigatório")
	    @Positive(message = "O salário deve ser positivo")
	    @Column(nullable = false)
	    private Double salario;

	    @NotNull(message = "A data de admissão é obrigatória")
	    @Column(nullable = false)
	    private LocalDate dataAdmissao;

	    // Getters/Setters
	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }

	    public String getNome() { return nome; }
	    public void setNome(String nome) { this.nome = nome; }

	    public String getEmail() { return email; }
	    public void setEmail(String email) { this.email = email; }

	    public String getCargo() { return cargo; }
	    public void setCargo(String cargo) { this.cargo = cargo; }

	    public Double getSalario() { return salario; }
	    public void setSalario(Double salario) { this.salario = salario; }

	    public LocalDate getDataAdmissao() { return dataAdmissao; }
	    public void setDataAdmissao(LocalDate dataAdmissao) { this.dataAdmissao = dataAdmissao; }
	}
