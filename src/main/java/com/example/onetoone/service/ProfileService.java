package com.example.onetoone.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.onetoone.entity.Profile;
import com.example.onetoone.entity.User;
import com.example.onetoone.repository.ProfileRepo;
import com.example.onetoone.repository.UserRepo;

@Service
public class ProfileService {

    private final ProfileRepo profileRepo;
    private UserRepo userRepo;

    public ProfileService(ProfileRepo profileRepo , UserRepo userRepo) {
        this.profileRepo = profileRepo;
        this.userRepo = userRepo;
    }

    public Profile createProfile(Profile profile) {
        if(profile.getUser() != null){
            profile.getUser().setProfile(profile);
            User savedUser = userRepo.save(profile.getUser());
            return savedUser.getProfile();

        }
        return null;
        // return profileRepo.save(profile);
    }

    public List<Profile> getAllProfiles() {
        return profileRepo.findAll();
    }

    public Profile getProfileById(Long id) {
        Profile profile = profileRepo.findById(id).orElse(null);
        System.out.println("PROFILE -> USERNAME : "+profile.getUser().getUserName());
        return profile;
    }

    public Profile updateProfile(Long id, Profile newProfile) {
        Profile existing = profileRepo.findById(id).orElse(null);

        if (existing != null) {
            existing.setFullname(newProfile.getFullname());
            existing.setPhone(newProfile.getPhone());
        }

        return profileRepo.save(existing);
    }

    public Profile deleteProfile(Long id) {
        Profile existing = profileRepo.findById(id).orElse(null);

        if (existing != null) {
            profileRepo.delete(existing);
        }

        return existing;
    }
}