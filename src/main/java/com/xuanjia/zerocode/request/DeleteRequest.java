package com.xuanjia.zerocode.request;

import lombok.Data;

import java.io.Serializable;

@Data
public class DeleteRequest implements Serializable {

    /**
     * id
     */
    private Long id;

    private static final Long SerialVersionUID = 1L;

}
