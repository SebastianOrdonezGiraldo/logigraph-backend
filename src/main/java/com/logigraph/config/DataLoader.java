package com.logigraph.config;

import com.logigraph.model.Conexion;
import com.logigraph.model.NodoLogistico;
import com.logigraph.model.TipoNodo;
import com.logigraph.repository.ConexionRepository;
import com.logigraph.repository.NodoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

	@Bean
	public CommandLineRunner cargarDatosDemo(NodoRepository nodoRepository, ConexionRepository conexionRepository) {
		return args -> {
			boolean nodosVacios = nodoRepository.findAll().isEmpty();
			boolean conexionesVacias = conexionRepository.findAll().isEmpty();

			if (!nodosVacios || !conexionesVacias) {
				return;
			}

			NodoLogistico bodegaCentral = nodoRepository.save(
					new NodoLogistico(null, "Bodega Central", TipoNodo.BODEGA, "Zona Industrial")
			);
			NodoLogistico centroNorte = nodoRepository.save(
					new NodoLogistico(null, "Centro Norte", TipoNodo.CENTRO_DISTRIBUCION, "Avenida Norte")
			);
			NodoLogistico tiendaSur = nodoRepository.save(
					new NodoLogistico(null, "Tienda Sur", TipoNodo.TIENDA, "Calle Sur")
			);
			NodoLogistico clienteA = nodoRepository.save(
					new NodoLogistico(null, "Cliente A", TipoNodo.CLIENTE, "Barrio Central")
			);

			conexionRepository.save(
					new Conexion(null, bodegaCentral.getId(), centroNorte.getId(), 12.0, 25.0, 8.0)
			);
			conexionRepository.save(
					new Conexion(null, centroNorte.getId(), tiendaSur.getId(), 9.0, 18.0, 6.0)
			);
			conexionRepository.save(
					new Conexion(null, tiendaSur.getId(), clienteA.getId(), 5.0, 10.0, 3.0)
			);
			conexionRepository.save(
					new Conexion(null, bodegaCentral.getId(), tiendaSur.getId(), 15.0, 30.0, 10.0)
			);
		};
	}
}
