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

public class DescribeSkillScanResultRequest extends AbstractModel {

    /**
    * <p>ZIP 文件的 SHA256 Hash<br>参数格式：sha256:&lt;64位hex&gt;</p>
    */
    @SerializedName("ContentHash")
    @Expose
    private String ContentHash;

    /**
    * <p>指定引擎版本号<br>取值参考：由 CreateSkillScan 接口返回</p>
    */
    @SerializedName("EngineVersion")
    @Expose
    private Long EngineVersion;

    /**
    * <p>报告签名地址有效期<br>单位：小时<br>默认值：8760（1年）<br>补充说明：对返回的 ReportURL 生效</p>
    */
    @SerializedName("ReportURLExpireHours")
    @Expose
    private Long ReportURLExpireHours;

    /**
     * Get <p>ZIP 文件的 SHA256 Hash<br>参数格式：sha256:&lt;64位hex&gt;</p> 
     * @return ContentHash <p>ZIP 文件的 SHA256 Hash<br>参数格式：sha256:&lt;64位hex&gt;</p>
     */
    public String getContentHash() {
        return this.ContentHash;
    }

    /**
     * Set <p>ZIP 文件的 SHA256 Hash<br>参数格式：sha256:&lt;64位hex&gt;</p>
     * @param ContentHash <p>ZIP 文件的 SHA256 Hash<br>参数格式：sha256:&lt;64位hex&gt;</p>
     */
    public void setContentHash(String ContentHash) {
        this.ContentHash = ContentHash;
    }

    /**
     * Get <p>指定引擎版本号<br>取值参考：由 CreateSkillScan 接口返回</p> 
     * @return EngineVersion <p>指定引擎版本号<br>取值参考：由 CreateSkillScan 接口返回</p>
     */
    public Long getEngineVersion() {
        return this.EngineVersion;
    }

    /**
     * Set <p>指定引擎版本号<br>取值参考：由 CreateSkillScan 接口返回</p>
     * @param EngineVersion <p>指定引擎版本号<br>取值参考：由 CreateSkillScan 接口返回</p>
     */
    public void setEngineVersion(Long EngineVersion) {
        this.EngineVersion = EngineVersion;
    }

    /**
     * Get <p>报告签名地址有效期<br>单位：小时<br>默认值：8760（1年）<br>补充说明：对返回的 ReportURL 生效</p> 
     * @return ReportURLExpireHours <p>报告签名地址有效期<br>单位：小时<br>默认值：8760（1年）<br>补充说明：对返回的 ReportURL 生效</p>
     */
    public Long getReportURLExpireHours() {
        return this.ReportURLExpireHours;
    }

    /**
     * Set <p>报告签名地址有效期<br>单位：小时<br>默认值：8760（1年）<br>补充说明：对返回的 ReportURL 生效</p>
     * @param ReportURLExpireHours <p>报告签名地址有效期<br>单位：小时<br>默认值：8760（1年）<br>补充说明：对返回的 ReportURL 生效</p>
     */
    public void setReportURLExpireHours(Long ReportURLExpireHours) {
        this.ReportURLExpireHours = ReportURLExpireHours;
    }

    public DescribeSkillScanResultRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeSkillScanResultRequest(DescribeSkillScanResultRequest source) {
        if (source.ContentHash != null) {
            this.ContentHash = new String(source.ContentHash);
        }
        if (source.EngineVersion != null) {
            this.EngineVersion = new Long(source.EngineVersion);
        }
        if (source.ReportURLExpireHours != null) {
            this.ReportURLExpireHours = new Long(source.ReportURLExpireHours);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ContentHash", this.ContentHash);
        this.setParamSimple(map, prefix + "EngineVersion", this.EngineVersion);
        this.setParamSimple(map, prefix + "ReportURLExpireHours", this.ReportURLExpireHours);

    }
}

