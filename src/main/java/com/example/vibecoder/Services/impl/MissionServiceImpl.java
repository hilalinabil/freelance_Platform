package com.example.vibecoder.Services.impl;

import com.example.vibecoder.Services.MissionService;
import com.example.vibecoder.entities.Mission;
import com.example.vibecoder.repositories.MissionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MissionServiceImpl implements MissionService {


    private final MissionRepository missionRepository;

    public MissionServiceImpl(MissionRepository missionRepository)
    {
        this.missionRepository = missionRepository;
    }

    public  List<Mission> getAllMissions()
    {
        return missionRepository.findAll();
    }

    public Mission getMissionByMissionId(Long missionId)
    {
        return missionRepository.findById(missionId).orElse(null);

    }

   public Mission saveMission (Mission mission)
    {
        return missionRepository.save(mission);
    }

    public void  deleteMissionByMissionId(Long missionId)
    {
        missionRepository.deleteById(missionId);
    }

    /*
    public Mission updateMission(Mission mission)
    {
        return missionRepository.save(mission);
    }
*/
}
