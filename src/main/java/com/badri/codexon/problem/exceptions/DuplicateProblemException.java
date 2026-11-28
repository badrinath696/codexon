package com.badri.codexon.problem.exceptions;

import com.badri.codexon.common.exception.BusinessException;

public class DuplicateProblemException extends BusinessException {
    public DuplicateProblemException(String title){
        super("This problem already exist with this title : "+title);
    }
}
