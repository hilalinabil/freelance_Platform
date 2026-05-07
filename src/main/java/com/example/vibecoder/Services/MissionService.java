package com.example.vibecoder.Services;

import com.example.vibecoder.entities.Mission;

import java.util.List;

public interface MissionService {
    List<Mission> getAllMissions();
    Mission getMissionByMissionId(Long missionId);
    Mission saveMission (Mission mission);
    void  deleteMissionByMissionId(Long missionId);
    //Mission updateMission(Mission mission);

}
