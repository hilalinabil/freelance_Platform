package com.example.vibecoder.controllers;


import com.example.vibecoder.Services.MissionService;
import com.example.vibecoder.entities.Mission;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/mission")
public class MissionController {

    private final MissionService missionService;

    public MissionController(MissionService missionService)
    {
        this.missionService = missionService;
    }

    @GetMapping
    public List<Mission> getMissions()
    {
        return  missionService.getAllMissions();

    }
    @GetMapping("/{id}")
    public Mission getMissionById(@PathVariable Long id)
    {
        if(id == null ){return null;}
        return missionService.getMissionByMissionId(id);
    }

    @PostMapping
    public Mission createMission(@RequestBody Mission mission)
    {
        return missionService.saveMission(mission);
    }

   /* @PutMapping("{/id}")
    public modifyMission(Mission mission) {
        return missionService.updateMission(mission);
    }
    */

    @DeleteMapping("/{id}")
    public void deleteMissionById(@PathVariable Long id)
    {
        if(id == null ){
            System.out.println("ID is null");

        }
        missionService.deleteMissionByMissionId(id);
        System.out.println("mission deleted successfully");
    }
}
