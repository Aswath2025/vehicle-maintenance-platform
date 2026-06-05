package com.examly.springapp.service;
import com.examly.springapp.model.RepairShop;
import com.examly.springapp.model.Review;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.RepairShopRepository;
import com.examly.springapp.repository.ReviewRepository;
import com.examly.springapp.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ReviewService {
    @Autowired
    private ReviewRepository reviewRepository;


    @Autowired
    private UserRepository UserRepository;



    @Autowired
    private RepairShopRepository RepairShopRepository;

    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    public Optional<Review> getReviewById(Long id) {
        return reviewRepository.findById(id);
    }

    public List<Review> getReviewsByRepairShop(Long repairShopId) {
        return reviewRepository.findByRepairShopId(repairShopId);
    }

    public List<Review> getReviewsByUser(Long userId) {
        return reviewRepository.findByUserId(userId);
    }

   
    public Review saveReview(Long userId, Long repairShopId, Review review) {
        User user = UserRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        RepairShop repairShop = RepairShopRepository.findById(repairShopId)
                .orElseThrow(() -> new RuntimeException("Repair Shop not found"));
        review.setUser(user);
        review.setRepairShop(repairShop);
        return reviewRepository.save(review);
    }

    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }
}