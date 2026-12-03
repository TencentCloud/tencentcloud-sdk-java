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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeAggregatedMetricsOutputFileRequest extends AbstractModel {

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * 聚合指标对比结果内容
    */
    @SerializedName("CSVContent")
    @Expose
    private String CSVContent;

    /**
    * 对比结果文件名称
    */
    @SerializedName("FileName")
    @Expose
    private String FileName;

    /**
     * Get <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p> 
     * @return TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public String getTiProjectId() {
        return this.TiProjectId;
    }

    /**
     * Set <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     * @param TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public void setTiProjectId(String TiProjectId) {
        this.TiProjectId = TiProjectId;
    }

    /**
     * Get 聚合指标对比结果内容 
     * @return CSVContent 聚合指标对比结果内容
     */
    public String getCSVContent() {
        return this.CSVContent;
    }

    /**
     * Set 聚合指标对比结果内容
     * @param CSVContent 聚合指标对比结果内容
     */
    public void setCSVContent(String CSVContent) {
        this.CSVContent = CSVContent;
    }

    /**
     * Get 对比结果文件名称 
     * @return FileName 对比结果文件名称
     */
    public String getFileName() {
        return this.FileName;
    }

    /**
     * Set 对比结果文件名称
     * @param FileName 对比结果文件名称
     */
    public void setFileName(String FileName) {
        this.FileName = FileName;
    }

    public DescribeAggregatedMetricsOutputFileRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAggregatedMetricsOutputFileRequest(DescribeAggregatedMetricsOutputFileRequest source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.CSVContent != null) {
            this.CSVContent = new String(source.CSVContent);
        }
        if (source.FileName != null) {
            this.FileName = new String(source.FileName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamSimple(map, prefix + "CSVContent", this.CSVContent);
        this.setParamSimple(map, prefix + "FileName", this.FileName);

    }
}

