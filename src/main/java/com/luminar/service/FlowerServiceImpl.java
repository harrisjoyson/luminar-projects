
package com.luminar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.Flower;
import com.luminar.repository.FlowerRepository;

@Service
public class FlowerServiceImpl implements FlowerService {

    @Autowired
    private FlowerRepository flowerRepository;

    // Save flower
    @Override
    public void saveItem(Flower flower) {
        flowerRepository.save(flower);
    }

    // Get all flowers
    @Override
    public List<Flower> getAllFlowers() {
        return flowerRepository.findAll();
    }

    // Find flower by ID
    @Override
    public Flower getFlowerById(Integer id) {
        return flowerRepository.findById(id).orElse(null);
    }

    // Update flower
    @Override
    public void updateFlower(Flower flower) {

        Flower existing = flowerRepository
                .findById(flower.getFlower_id())
                .orElse(null);

        if (existing != null) {

            existing.setFlowerName(flower.getFlowerName());
            existing.setRate(flower.getRate());
            existing.setStock(flower.getStock());

            flowerRepository.save(existing);
        }
    }

    // Delete flower
    @Override
    public void deleteFlower(Integer id) {
        flowerRepository.deleteById(id);
    }
}
