package com.example.redisdemo.service;

import com.example.redisdemo.entity.Resident;
import com.example.redisdemo.repository.ResidentRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResidentService {

    private final ResidentRepository residentRepository;

    public ResidentService(ResidentRepository residentRepository) {
        this.residentRepository = residentRepository;
    }

    @Cacheable(value = "residents", key = "#id")
    public Resident getById(Long id) {
        System.out.println(">>> 查询数据库: getById(" + id + ")");
        return residentRepository.findById(id).orElse(null);
    }

    @Cacheable(value = "residents", key = "'all'")
    public List<Resident> getAll() {
        System.out.println(">>> 查询数据库: getAll()");
        return residentRepository.findAll();
    }

    @CachePut(value = "residents", key = "#result.id")
    public Resident create(Resident resident) {
        System.out.println(">>> 创建新居民: create(" + resident.getName() + ")");
        return residentRepository.save(resident);
    }

    @CachePut(value = "residents", key = "#result.id")
    public Resident update(Resident resident) {
        System.out.println(">>> 更新数据库并刷新缓存: update(" + resident.getId() + ")");
        return residentRepository.save(resident);
    }

    @CacheEvict(value = "residents", key = "#id", beforeInvocation = true)
    public void deleteById(Long id) {
        if (residentRepository.existsById(id)) {
            System.out.println(">>> 删除数据库记录并清除缓存: deleteById(" + id + ")");
            residentRepository.deleteById(id);
        } else {
            System.out.println(">>> 记录不存在，仅清除缓存: deleteById(" + id + ")");
        }
    }

    @CacheEvict(value = "residents", allEntries = true)
    public void clearAllCache() {
        System.out.println(">>> 清除 residents 所有缓存");
    }
}
