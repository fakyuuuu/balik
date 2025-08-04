package com.example.demo.mapper;

import com.example.demo.dto.DonemDTO;
import com.example.demo.entity.Donem;
import com.example.demo.entity.Skala;
import com.example.demo.entity.HarfSkala;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface DonemMapper {

    @Mapping(source = "skalaTanim.skalaTanimNo", target = "skalaTanimNo")
    @Mapping(source = "harfSkalaTanim.harfSkalaTanimNo", target = "harfSkalaTanimNo")
    DonemDTO toDto(Donem entity);

    @Mapping(target = "skalaTanim", source = "skalaTanimNo", qualifiedByName = "toSkala")
    @Mapping(target = "harfSkalaTanim", source = "harfSkalaTanimNo", qualifiedByName = "toHarfSkala")
    Donem toEntity(DonemDTO dto);

    @Mapping(target = "skalaTanim", source = "skalaTanimNo", qualifiedByName = "toSkala")
    @Mapping(target = "harfSkalaTanim", source = "harfSkalaTanimNo", qualifiedByName = "toHarfSkala")
    void updateEntityFromDto(DonemDTO dto, @MappingTarget Donem entity);

    @Named("toSkala")
    static Skala toSkala(Long skalaTanimNo) {
        if (skalaTanimNo == null) {
            return null;
        }
        Skala skala = new Skala();
        skala.setSkalaTanimNo(skalaTanimNo);
        return skala;
    }

    @Named("toHarfSkala")
    static HarfSkala toHarfSkala(Long harfSkalaTanimNo) {
        if (harfSkalaTanimNo == null) {
            return null;
        }
        HarfSkala harfSkala = new HarfSkala();
        harfSkala.setHarfSkalaTanimNo(HarfSkalaTanimNo);
        return harfSkala;
    }
}
