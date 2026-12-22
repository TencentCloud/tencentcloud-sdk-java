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

public class ModifyLogAnalysisSplunkDeliveryConfigRequest extends AbstractModel {

    /**
    * <p>SPLUNK 投递接入配置</p>
    */
    @SerializedName("SPLUNKConfig")
    @Expose
    private LogAnalysisSplunkConfig SPLUNKConfig;

    /**
    * <p>投递配置详情</p>
    */
    @SerializedName("DeliveryConfigs")
    @Expose
    private LogAnalysisDeliveryConfig [] DeliveryConfigs;

    /**
    * <p>集团账号的成员id</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>多账号场景下数据来源成员AppId列表</p>
    */
    @SerializedName("SourceAppIds")
    @Expose
    private Long [] SourceAppIds;

    /**
     * Get <p>SPLUNK 投递接入配置</p> 
     * @return SPLUNKConfig <p>SPLUNK 投递接入配置</p>
     */
    public LogAnalysisSplunkConfig getSPLUNKConfig() {
        return this.SPLUNKConfig;
    }

    /**
     * Set <p>SPLUNK 投递接入配置</p>
     * @param SPLUNKConfig <p>SPLUNK 投递接入配置</p>
     */
    public void setSPLUNKConfig(LogAnalysisSplunkConfig SPLUNKConfig) {
        this.SPLUNKConfig = SPLUNKConfig;
    }

    /**
     * Get <p>投递配置详情</p> 
     * @return DeliveryConfigs <p>投递配置详情</p>
     */
    public LogAnalysisDeliveryConfig [] getDeliveryConfigs() {
        return this.DeliveryConfigs;
    }

    /**
     * Set <p>投递配置详情</p>
     * @param DeliveryConfigs <p>投递配置详情</p>
     */
    public void setDeliveryConfigs(LogAnalysisDeliveryConfig [] DeliveryConfigs) {
        this.DeliveryConfigs = DeliveryConfigs;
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

    /**
     * Get <p>多账号场景下数据来源成员AppId列表</p> 
     * @return SourceAppIds <p>多账号场景下数据来源成员AppId列表</p>
     */
    public Long [] getSourceAppIds() {
        return this.SourceAppIds;
    }

    /**
     * Set <p>多账号场景下数据来源成员AppId列表</p>
     * @param SourceAppIds <p>多账号场景下数据来源成员AppId列表</p>
     */
    public void setSourceAppIds(Long [] SourceAppIds) {
        this.SourceAppIds = SourceAppIds;
    }

    public ModifyLogAnalysisSplunkDeliveryConfigRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyLogAnalysisSplunkDeliveryConfigRequest(ModifyLogAnalysisSplunkDeliveryConfigRequest source) {
        if (source.SPLUNKConfig != null) {
            this.SPLUNKConfig = new LogAnalysisSplunkConfig(source.SPLUNKConfig);
        }
        if (source.DeliveryConfigs != null) {
            this.DeliveryConfigs = new LogAnalysisDeliveryConfig[source.DeliveryConfigs.length];
            for (int i = 0; i < source.DeliveryConfigs.length; i++) {
                this.DeliveryConfigs[i] = new LogAnalysisDeliveryConfig(source.DeliveryConfigs[i]);
            }
        }
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.SourceAppIds != null) {
            this.SourceAppIds = new Long[source.SourceAppIds.length];
            for (int i = 0; i < source.SourceAppIds.length; i++) {
                this.SourceAppIds[i] = new Long(source.SourceAppIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "SPLUNKConfig.", this.SPLUNKConfig);
        this.setParamArrayObj(map, prefix + "DeliveryConfigs.", this.DeliveryConfigs);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamArraySimple(map, prefix + "SourceAppIds.", this.SourceAppIds);

    }
}

