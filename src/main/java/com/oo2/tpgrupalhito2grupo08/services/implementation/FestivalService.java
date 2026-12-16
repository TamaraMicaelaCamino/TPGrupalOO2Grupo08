package com.oo2.tpgrupalhito2grupo08.services.implementation;
import com.oo2.tpgrupalhito2grupo08.dtos.FestivalDTO;
import com.oo2.tpgrupalhito2grupo08.dtos.FestivalRequestDTO;
import com.oo2.tpgrupalhito2grupo08.entities.Costo;
import com.oo2.tpgrupalhito2grupo08.entities.Festival;
import com.oo2.tpgrupalhito2grupo08.exceptions.FestivalDuplicadoException;
import com.oo2.tpgrupalhito2grupo08.repositories.IFestivalRepository;
import com.oo2.tpgrupalhito2grupo08.services.IFestivalService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class FestivalService implements IFestivalService {

    private final ModelMapper modelMapper;
    private final IFestivalRepository festivalRepository;

    public FestivalService(IFestivalRepository festivalRepository, ModelMapper modelMapper){
        this.festivalRepository=festivalRepository;
        this.modelMapper=modelMapper;
    }

    @Override
    public List<FestivalDTO> traerTodos() {
        List<FestivalDTO> festivalDTOS = new ArrayList<>();
        for (Festival festival : festivalRepository.findAll()){
            FestivalDTO dto = modelMapper.map(festival, FestivalDTO.class);
            festivalDTOS.add(dto);
        }
        return festivalDTOS;
    }

    @Override
    public FestivalDTO traerPorId(Long idFestival) {
        Festival festival = festivalRepository
                .findById(idFestival)
                .orElseThrow(()
                        -> new IllegalArgumentException("ERROR, ID INEXISTENTE"+ idFestival));
        return modelMapper.map(festival, FestivalDTO.class);
    }

    @Override
    public Festival buscarFestival(Long idFestival) {
        return festivalRepository.findById(idFestival)
                .orElseThrow(() -> new IllegalArgumentException(
                        "El festival no existe, id: " + idFestival));
    }

    @Override
    public List<FestivalDTO> traerActivos() {
        List<FestivalDTO> festivalDTOS = new ArrayList<>();
        for (Festival festival : festivalRepository.buscarActivos()) {
            FestivalDTO dto = modelMapper.map(festival, FestivalDTO.class);
            festivalDTOS.add(dto);
        }
        return festivalDTOS;
    }

    @Override
    public FestivalDTO crearFestival(FestivalRequestDTO requestDTO) {
        // El constructor valida las fechas
        Festival festival = new Festival(requestDTO.getNombre(), requestDTO.getTemporada(),
                requestDTO.getFechaInicio(), requestDTO.getFechaFin(), null);

        int anio = requestDTO.getFechaInicio().getYear();
        boolean existe = festivalRepository
                .existsByNombreIgnoreCaseAndTemporadaIgnoreCaseAndFechaInicioBetween(
                        requestDTO.getNombre(), requestDTO.getTemporada(),
                        LocalDate.of(anio, 1, 1), LocalDate.of(anio, 12, 31));
        if (existe) {
            throw new FestivalDuplicadoException(
                    "Ya existe ese festival con esos valores en la BD");
        }

        festival.setActivo(requestDTO.getActivo() == null || requestDTO.getActivo());
        festival.setCosto(costoEstandar());
        return modelMapper.map(festivalRepository.save(festival), FestivalDTO.class);
    }

    @Override
    public List<FestivalDTO> filtrar(String temporada, Boolean activo, LocalDate fechaInicio) {
        return festivalRepository.filtrar(temporada, activo, fechaInicio).stream()
                .map(f -> modelMapper.map(f, FestivalDTO.class))
                .toList();
    }

    // Cada festival nace con su propio costo, cargado con valores estándar por defecto, para simplificar el alta
    private Costo costoEstandar() {
        Costo c = new Costo();
        c.setCostoSuperficie(500.0);
        c.setCostoMontaje(10.0);
        c.setPlusElectricidad(2000.0);
        c.setSueldoBase(100000.0);
        c.setPlusCocinero(150000.0);
        c.setPlusAyudante(100000.0);
        c.setPlusLavaplatos(50000.0);
        c.setPlusAntiguedad(5000.0);
        return c;
    }


}
