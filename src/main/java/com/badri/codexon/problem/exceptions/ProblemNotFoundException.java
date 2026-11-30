package com.badri.codexon.problem.exceptions;

import com.badri.codexon.common.exception.BusinessException;

public class ProblemNotFoundException extends BusinessException {
    public ProblemNotFoundException(Long problemId){
        super(
              "Invalid id! There is no problem with id: "+problemId
        );
    }
}
