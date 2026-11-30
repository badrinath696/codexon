package com.badri.codexon.problem.exceptions;

import com.badri.codexon.common.exception.BusinessException;

public class ProblemTagNotFoundException extends BusinessException {
    public ProblemTagNotFoundException(Long id) {
        super("There is no ProblemTag with id:"+id);
    }
}
