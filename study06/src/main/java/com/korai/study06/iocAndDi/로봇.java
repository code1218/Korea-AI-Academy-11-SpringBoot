package com.korai.study06.iocAndDi;

import lombok.Data;

@Data
public class 로봇 {
    private 무기 w;

    public 로봇(무기 w) {
        this.w = w;
    }

    public void 공격() {
        w.무기사용();
    }
}
