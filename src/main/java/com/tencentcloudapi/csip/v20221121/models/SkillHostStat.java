/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SkillHostStat extends AbstractModel {

    /**
    * <p>该主机的技能扫描未处理告警数</p>
    */
    @SerializedName("AlertCount")
    @Expose
    private Long AlertCount;

    /**
     * Get <p>该主机的技能扫描未处理告警数</p> 
     * @return AlertCount <p>该主机的技能扫描未处理告警数</p>
     */
    public Long getAlertCount() {
        return this.AlertCount;
    }

    /**
     * Set <p>该主机的技能扫描未处理告警数</p>
     * @param AlertCount <p>该主机的技能扫描未处理告警数</p>
     */
    public void setAlertCount(Long AlertCount) {
        this.AlertCount = AlertCount;
    }

    public SkillHostStat() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SkillHostStat(SkillHostStat source) {
        if (source.AlertCount != null) {
            this.AlertCount = new Long(source.AlertCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AlertCount", this.AlertCount);

    }
}

