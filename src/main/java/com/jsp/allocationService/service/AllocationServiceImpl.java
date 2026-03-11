package com.jsp.allocationService.service;

import com.jsp.allocationService.entity.AllocationEntity;
import com.jsp.allocationService.repository.AllocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
public class AllocationServiceImpl implements AllocationService {
    @Autowired
    private AllocationRepository allocationRepository;

    @Override
    public void processAllocation(List<Map<String, Object>> allocationList) {
        List<AllocationEntity> allocationEntityList = allocationList.stream().flatMap(map -> {
            Integer frequency = map.get("frequency") != null ? (Integer) map.get("frequency") : 5;

            return IntStream.range(0, frequency)
                    .mapToObj(i -> {
                        AllocationEntity allocationEntity = new AllocationEntity();
                        allocationEntity.setAllocationYear("PENDING");
                        allocationEntity.setPlannedAllocationDate(new Date());
                        allocationEntity.setAllocationYear(new Date.getYear());
                        allocationEntity.setCreatedDate(new Date());
                        return allocationEntity;
                    });
        }).collect(Collectors.toList());
    }
//    public void processAllocation(List<Map<String, Object>> allocationList) {
//        for (Map<String,Object> allocation:allocationList){
//            Integer frequency=(Integer) allocation.get("frequency");
//            Double grantNumber=(Double) allocation.get("grantNumbers");
//            Double allocationNumber=grantNumber/frequency;
//            for (int i=0;i<frequency;i++){
//                allocationEntity entity=new allocationEntity();
//                  entity.setStatus("pending");
//        }
//    }
//    allocationRepository.saveAll(entityList);
}

