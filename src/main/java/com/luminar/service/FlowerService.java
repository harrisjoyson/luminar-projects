
package com.luminar.service;

import java.util.List;
import com.luminar.entity.Flower;

public interface FlowerService {

    void saveItem(Flower flower);

    List<Flower> getAllFlowers();

    Flower getFlowerById(Integer id);

    void updateFlower(Flower flower);

    void deleteFlower(Integer id);
}
