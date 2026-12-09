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
package com.tencentcloudapi.cloudapp.v20220530.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SendMeasuresRequest extends AbstractModel {

    /**
    * <p>云应用实例 ID</p>
    */
    @SerializedName("CloudappId")
    @Expose
    private String CloudappId;

    /**
    * <p>用量推送时间</p>
    */
    @SerializedName("ReportDate")
    @Expose
    private String ReportDate;

    /**
    * <p>用量明细列表</p>
    */
    @SerializedName("DosageList")
    @Expose
    private DosageData [] DosageList;

    /**
    * <p>用量推送参数，取值为云应用商品后付费项定义的推量参数（ID）</p>
    */
    @SerializedName("DosageType")
    @Expose
    private String DosageType;

    /**
     * Get <p>云应用实例 ID</p> 
     * @return CloudappId <p>云应用实例 ID</p>
     */
    public String getCloudappId() {
        return this.CloudappId;
    }

    /**
     * Set <p>云应用实例 ID</p>
     * @param CloudappId <p>云应用实例 ID</p>
     */
    public void setCloudappId(String CloudappId) {
        this.CloudappId = CloudappId;
    }

    /**
     * Get <p>用量推送时间</p> 
     * @return ReportDate <p>用量推送时间</p>
     */
    public String getReportDate() {
        return this.ReportDate;
    }

    /**
     * Set <p>用量推送时间</p>
     * @param ReportDate <p>用量推送时间</p>
     */
    public void setReportDate(String ReportDate) {
        this.ReportDate = ReportDate;
    }

    /**
     * Get <p>用量明细列表</p> 
     * @return DosageList <p>用量明细列表</p>
     */
    public DosageData [] getDosageList() {
        return this.DosageList;
    }

    /**
     * Set <p>用量明细列表</p>
     * @param DosageList <p>用量明细列表</p>
     */
    public void setDosageList(DosageData [] DosageList) {
        this.DosageList = DosageList;
    }

    /**
     * Get <p>用量推送参数，取值为云应用商品后付费项定义的推量参数（ID）</p> 
     * @return DosageType <p>用量推送参数，取值为云应用商品后付费项定义的推量参数（ID）</p>
     */
    public String getDosageType() {
        return this.DosageType;
    }

    /**
     * Set <p>用量推送参数，取值为云应用商品后付费项定义的推量参数（ID）</p>
     * @param DosageType <p>用量推送参数，取值为云应用商品后付费项定义的推量参数（ID）</p>
     */
    public void setDosageType(String DosageType) {
        this.DosageType = DosageType;
    }

    public SendMeasuresRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SendMeasuresRequest(SendMeasuresRequest source) {
        if (source.CloudappId != null) {
            this.CloudappId = new String(source.CloudappId);
        }
        if (source.ReportDate != null) {
            this.ReportDate = new String(source.ReportDate);
        }
        if (source.DosageList != null) {
            this.DosageList = new DosageData[source.DosageList.length];
            for (int i = 0; i < source.DosageList.length; i++) {
                this.DosageList[i] = new DosageData(source.DosageList[i]);
            }
        }
        if (source.DosageType != null) {
            this.DosageType = new String(source.DosageType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CloudappId", this.CloudappId);
        this.setParamSimple(map, prefix + "ReportDate", this.ReportDate);
        this.setParamArrayObj(map, prefix + "DosageList.", this.DosageList);
        this.setParamSimple(map, prefix + "DosageType", this.DosageType);

    }
}

