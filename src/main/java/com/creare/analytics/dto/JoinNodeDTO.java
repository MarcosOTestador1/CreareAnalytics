package com.creare.analytics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JoinNodeDTO {

    private String tableName;

    private JoinNodeDTO parent;

}