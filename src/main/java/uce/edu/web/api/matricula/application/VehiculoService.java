package uce.edu.web.api.matricula.application;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.web.api.matricula.application.representation.VehiculoRepresentation;
import uce.edu.web.api.matricula.domain.Vehiculo;
import uce.edu.web.api.matricula.infrastructure.VehiculoRepository;

@ApplicationScoped
public class VehiculoService {

    @Inject
    private VehiculoRepository vehiculoRepository;

    public List<VehiculoRepresentation> buscarTodos() {
        List<Vehiculo> vehiculos = vehiculoRepository.listAll();
        return vehiculos.stream()
                .map(this::convertirARepresentation)
                .toList();
    }

    @Transactional
    public VehiculoRepresentation guardar(VehiculoRepresentation vehiculo) {
        Vehiculo entidad = convertirAEntidad(vehiculo);
        this.vehiculoRepository.persist(entidad);
        return convertirARepresentation(entidad);
    }

    @Transactional
    public boolean eliminar(Integer id) {
        Vehiculo vehiculo = vehiculoRepository.findById(id.longValue());
        if (vehiculo != null) {
            this.vehiculoRepository.delete(vehiculo);
            return true;
        }
        return false;
    }

    public VehiculoRepresentation buscarPorId(Integer id) {
        Vehiculo vehiculo = vehiculoRepository.findById(id.longValue());
        return vehiculo != null ? convertirARepresentation(vehiculo) : null;
    }

    public VehiculoRepresentation convertirARepresentation(Vehiculo vehiculo) {
        VehiculoRepresentation representation = new VehiculoRepresentation();
        representation.setId(vehiculo.getId());
        representation.setMarca(vehiculo.getMarca());
        representation.setModelo(vehiculo.getModelo());
        representation.setChasis(vehiculo.getChasis());
        representation.setFechaFabricacion(vehiculo.getFechaFabricacion());
        representation.setFechaMatricula(vehiculo.getFechaMatricula());
        return representation;
    }

    public Vehiculo convertirAEntidad(VehiculoRepresentation representation) {
        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setId(representation.getId());
        vehiculo.setMarca(representation.getMarca());
        vehiculo.setModelo(representation.getModelo());
        vehiculo.setChasis(representation.getChasis());
        vehiculo.setFechaFabricacion(representation.getFechaFabricacion());
        vehiculo.setFechaMatricula(representation.getFechaMatricula());
        return vehiculo;
    }
}
