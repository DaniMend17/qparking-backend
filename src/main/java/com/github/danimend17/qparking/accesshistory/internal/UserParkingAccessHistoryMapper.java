package com.github.danimend17.qparking.accesshistory.internal;

import com.github.danimend17.qparking.accesshistory.UserParkingAccessHistoryDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserParkingAccessHistoryMapper {

    @Mapping(target = "accessHistoryId", ignore = true)
    @Mapping(target = "registeredAt", ignore = true)
    UserParkingAccessHistory toModel(UserParkingAccessHistoryDto dto);

}
