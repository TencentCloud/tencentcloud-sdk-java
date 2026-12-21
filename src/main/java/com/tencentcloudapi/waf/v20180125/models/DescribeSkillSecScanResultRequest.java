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
package com.tencentcloudapi.waf.v20180125.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeSkillSecScanResultRequest extends AbstractModel {

    /**
    * <p>服务ID，可通过查询大模型SDK接入列表接口（DescribeLLMSdkAccess）获取或在控制台查看</p>
    */
    @SerializedName("ServiceId")
    @Expose
    private String ServiceId;

    /**
    * <p>上传接口 UploadSkillSecScan 返回的检测任务唯一标识</p>
    */
    @SerializedName("ContentHash")
    @Expose
    private String ContentHash;

    /**
    * <p>返回语言。支持 zh / en，默认 zh</p>
    */
    @SerializedName("Lang")
    @Expose
    private String Lang;

    /**
     * Get <p>服务ID，可通过查询大模型SDK接入列表接口（DescribeLLMSdkAccess）获取或在控制台查看</p> 
     * @return ServiceId <p>服务ID，可通过查询大模型SDK接入列表接口（DescribeLLMSdkAccess）获取或在控制台查看</p>
     */
    public String getServiceId() {
        return this.ServiceId;
    }

    /**
     * Set <p>服务ID，可通过查询大模型SDK接入列表接口（DescribeLLMSdkAccess）获取或在控制台查看</p>
     * @param ServiceId <p>服务ID，可通过查询大模型SDK接入列表接口（DescribeLLMSdkAccess）获取或在控制台查看</p>
     */
    public void setServiceId(String ServiceId) {
        this.ServiceId = ServiceId;
    }

    /**
     * Get <p>上传接口 UploadSkillSecScan 返回的检测任务唯一标识</p> 
     * @return ContentHash <p>上传接口 UploadSkillSecScan 返回的检测任务唯一标识</p>
     */
    public String getContentHash() {
        return this.ContentHash;
    }

    /**
     * Set <p>上传接口 UploadSkillSecScan 返回的检测任务唯一标识</p>
     * @param ContentHash <p>上传接口 UploadSkillSecScan 返回的检测任务唯一标识</p>
     */
    public void setContentHash(String ContentHash) {
        this.ContentHash = ContentHash;
    }

    /**
     * Get <p>返回语言。支持 zh / en，默认 zh</p> 
     * @return Lang <p>返回语言。支持 zh / en，默认 zh</p>
     */
    public String getLang() {
        return this.Lang;
    }

    /**
     * Set <p>返回语言。支持 zh / en，默认 zh</p>
     * @param Lang <p>返回语言。支持 zh / en，默认 zh</p>
     */
    public void setLang(String Lang) {
        this.Lang = Lang;
    }

    public DescribeSkillSecScanResultRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeSkillSecScanResultRequest(DescribeSkillSecScanResultRequest source) {
        if (source.ServiceId != null) {
            this.ServiceId = new String(source.ServiceId);
        }
        if (source.ContentHash != null) {
            this.ContentHash = new String(source.ContentHash);
        }
        if (source.Lang != null) {
            this.Lang = new String(source.Lang);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ServiceId", this.ServiceId);
        this.setParamSimple(map, prefix + "ContentHash", this.ContentHash);
        this.setParamSimple(map, prefix + "Lang", this.Lang);

    }
}

