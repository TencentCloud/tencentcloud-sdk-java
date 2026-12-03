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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIGWQuotaAlarmStatistics extends AbstractModel {

    /**
    * <p>超限个数</p>
    */
    @SerializedName("ExceededCount")
    @Expose
    private Long ExceededCount;

    /**
    * <p>临近限制个数</p>
    */
    @SerializedName("NearLimitCount")
    @Expose
    private Long NearLimitCount;

    /**
    * <p>预警个数</p>
    */
    @SerializedName("WarningCount")
    @Expose
    private Long WarningCount;

    /**
    * <p>预警总数</p>
    */
    @SerializedName("TotalAlarmCount")
    @Expose
    private Long TotalAlarmCount;

    /**
     * Get <p>超限个数</p> 
     * @return ExceededCount <p>超限个数</p>
     */
    public Long getExceededCount() {
        return this.ExceededCount;
    }

    /**
     * Set <p>超限个数</p>
     * @param ExceededCount <p>超限个数</p>
     */
    public void setExceededCount(Long ExceededCount) {
        this.ExceededCount = ExceededCount;
    }

    /**
     * Get <p>临近限制个数</p> 
     * @return NearLimitCount <p>临近限制个数</p>
     */
    public Long getNearLimitCount() {
        return this.NearLimitCount;
    }

    /**
     * Set <p>临近限制个数</p>
     * @param NearLimitCount <p>临近限制个数</p>
     */
    public void setNearLimitCount(Long NearLimitCount) {
        this.NearLimitCount = NearLimitCount;
    }

    /**
     * Get <p>预警个数</p> 
     * @return WarningCount <p>预警个数</p>
     */
    public Long getWarningCount() {
        return this.WarningCount;
    }

    /**
     * Set <p>预警个数</p>
     * @param WarningCount <p>预警个数</p>
     */
    public void setWarningCount(Long WarningCount) {
        this.WarningCount = WarningCount;
    }

    /**
     * Get <p>预警总数</p> 
     * @return TotalAlarmCount <p>预警总数</p>
     */
    public Long getTotalAlarmCount() {
        return this.TotalAlarmCount;
    }

    /**
     * Set <p>预警总数</p>
     * @param TotalAlarmCount <p>预警总数</p>
     */
    public void setTotalAlarmCount(Long TotalAlarmCount) {
        this.TotalAlarmCount = TotalAlarmCount;
    }

    public AIGWQuotaAlarmStatistics() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWQuotaAlarmStatistics(AIGWQuotaAlarmStatistics source) {
        if (source.ExceededCount != null) {
            this.ExceededCount = new Long(source.ExceededCount);
        }
        if (source.NearLimitCount != null) {
            this.NearLimitCount = new Long(source.NearLimitCount);
        }
        if (source.WarningCount != null) {
            this.WarningCount = new Long(source.WarningCount);
        }
        if (source.TotalAlarmCount != null) {
            this.TotalAlarmCount = new Long(source.TotalAlarmCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ExceededCount", this.ExceededCount);
        this.setParamSimple(map, prefix + "NearLimitCount", this.NearLimitCount);
        this.setParamSimple(map, prefix + "WarningCount", this.WarningCount);
        this.setParamSimple(map, prefix + "TotalAlarmCount", this.TotalAlarmCount);

    }
}

