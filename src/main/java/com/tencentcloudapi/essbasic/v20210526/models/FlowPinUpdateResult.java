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
package com.tencentcloudapi.essbasic.v20210526.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class FlowPinUpdateResult extends AbstractModel {

    /**
    * <p>合同ID</p>
    */
    @SerializedName("FlowId")
    @Expose
    private String FlowId;

    /**
    * <p>此合同下签署人PinCode更新汇总结果状态</p><p>枚举值：</p><ul><li>0： 全部成功</li><li>1： 部分成功 </li><li>2： 全部失败</li></ul>
    */
    @SerializedName("ResultStatus")
    @Expose
    private Long ResultStatus;

    /**
    * <p>此合同下所有签署人PinCode更新的具体结果</p>
    */
    @SerializedName("ApproverResults")
    @Expose
    private ApproverPinUpdateResult [] ApproverResults;

    /**
     * Get <p>合同ID</p> 
     * @return FlowId <p>合同ID</p>
     */
    public String getFlowId() {
        return this.FlowId;
    }

    /**
     * Set <p>合同ID</p>
     * @param FlowId <p>合同ID</p>
     */
    public void setFlowId(String FlowId) {
        this.FlowId = FlowId;
    }

    /**
     * Get <p>此合同下签署人PinCode更新汇总结果状态</p><p>枚举值：</p><ul><li>0： 全部成功</li><li>1： 部分成功 </li><li>2： 全部失败</li></ul> 
     * @return ResultStatus <p>此合同下签署人PinCode更新汇总结果状态</p><p>枚举值：</p><ul><li>0： 全部成功</li><li>1： 部分成功 </li><li>2： 全部失败</li></ul>
     */
    public Long getResultStatus() {
        return this.ResultStatus;
    }

    /**
     * Set <p>此合同下签署人PinCode更新汇总结果状态</p><p>枚举值：</p><ul><li>0： 全部成功</li><li>1： 部分成功 </li><li>2： 全部失败</li></ul>
     * @param ResultStatus <p>此合同下签署人PinCode更新汇总结果状态</p><p>枚举值：</p><ul><li>0： 全部成功</li><li>1： 部分成功 </li><li>2： 全部失败</li></ul>
     */
    public void setResultStatus(Long ResultStatus) {
        this.ResultStatus = ResultStatus;
    }

    /**
     * Get <p>此合同下所有签署人PinCode更新的具体结果</p> 
     * @return ApproverResults <p>此合同下所有签署人PinCode更新的具体结果</p>
     */
    public ApproverPinUpdateResult [] getApproverResults() {
        return this.ApproverResults;
    }

    /**
     * Set <p>此合同下所有签署人PinCode更新的具体结果</p>
     * @param ApproverResults <p>此合同下所有签署人PinCode更新的具体结果</p>
     */
    public void setApproverResults(ApproverPinUpdateResult [] ApproverResults) {
        this.ApproverResults = ApproverResults;
    }

    public FlowPinUpdateResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public FlowPinUpdateResult(FlowPinUpdateResult source) {
        if (source.FlowId != null) {
            this.FlowId = new String(source.FlowId);
        }
        if (source.ResultStatus != null) {
            this.ResultStatus = new Long(source.ResultStatus);
        }
        if (source.ApproverResults != null) {
            this.ApproverResults = new ApproverPinUpdateResult[source.ApproverResults.length];
            for (int i = 0; i < source.ApproverResults.length; i++) {
                this.ApproverResults[i] = new ApproverPinUpdateResult(source.ApproverResults[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FlowId", this.FlowId);
        this.setParamSimple(map, prefix + "ResultStatus", this.ResultStatus);
        this.setParamArrayObj(map, prefix + "ApproverResults.", this.ApproverResults);

    }
}

