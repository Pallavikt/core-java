package com.xworkz.lambda;

@FunctionalInterface
public interface VotingEligibility {
    boolean canVote(int age);
}
