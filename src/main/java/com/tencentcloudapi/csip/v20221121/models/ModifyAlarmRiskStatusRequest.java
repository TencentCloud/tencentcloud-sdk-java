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

public class ModifyAlarmRiskStatusRequest extends AbstractModel {

    /**
    * <p>告警或者风险id</p>
    */
    @SerializedName("AlarmRiskIdSet")
    @Expose
    private CosAlarmRiskIdInfo [] AlarmRiskIdSet;

    /**
    * <p>风险或告警状态  1 告警 2风险</p>
    */
    @SerializedName("AlarmRiskType")
    @Expose
    private Long AlarmRiskType;

    /**
    * <p>处置状态</p>
    */
    @SerializedName("HandleStatus")
    @Expose
    private Long HandleStatus;

    /**
    * <p>集团账号的成员id</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
     * Get <p>告警或者风险id</p> 
     * @return AlarmRiskIdSet <p>告警或者风险id</p>
     */
    public CosAlarmRiskIdInfo [] getAlarmRiskIdSet() {
        return this.AlarmRiskIdSet;
    }

    /**
     * Set <p>告警或者风险id</p>
     * @param AlarmRiskIdSet <p>告警或者风险id</p>
     */
    public void setAlarmRiskIdSet(CosAlarmRiskIdInfo [] AlarmRiskIdSet) {
        this.AlarmRiskIdSet = AlarmRiskIdSet;
    }

    /**
     * Get <p>风险或告警状态  1 告警 2风险</p> 
     * @return AlarmRiskType <p>风险或告警状态  1 告警 2风险</p>
     */
    public Long getAlarmRiskType() {
        return this.AlarmRiskType;
    }

    /**
     * Set <p>风险或告警状态  1 告警 2风险</p>
     * @param AlarmRiskType <p>风险或告警状态  1 告警 2风险</p>
     */
    public void setAlarmRiskType(Long AlarmRiskType) {
        this.AlarmRiskType = AlarmRiskType;
    }

    /**
     * Get <p>处置状态</p> 
     * @return HandleStatus <p>处置状态</p>
     */
    public Long getHandleStatus() {
        return this.HandleStatus;
    }

    /**
     * Set <p>处置状态</p>
     * @param HandleStatus <p>处置状态</p>
     */
    public void setHandleStatus(Long HandleStatus) {
        this.HandleStatus = HandleStatus;
    }

    /**
     * Get <p>集团账号的成员id</p> 
     * @return MemberId <p>集团账号的成员id</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>集团账号的成员id</p>
     * @param MemberId <p>集团账号的成员id</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    public ModifyAlarmRiskStatusRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyAlarmRiskStatusRequest(ModifyAlarmRiskStatusRequest source) {
        if (source.AlarmRiskIdSet != null) {
            this.AlarmRiskIdSet = new CosAlarmRiskIdInfo[source.AlarmRiskIdSet.length];
            for (int i = 0; i < source.AlarmRiskIdSet.length; i++) {
                this.AlarmRiskIdSet[i] = new CosAlarmRiskIdInfo(source.AlarmRiskIdSet[i]);
            }
        }
        if (source.AlarmRiskType != null) {
            this.AlarmRiskType = new Long(source.AlarmRiskType);
        }
        if (source.HandleStatus != null) {
            this.HandleStatus = new Long(source.HandleStatus);
        }
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "AlarmRiskIdSet.", this.AlarmRiskIdSet);
        this.setParamSimple(map, prefix + "AlarmRiskType", this.AlarmRiskType);
        this.setParamSimple(map, prefix + "HandleStatus", this.HandleStatus);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);

    }
}

