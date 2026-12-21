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

public class SkillVirusDetectionResult extends AbstractModel {

    /**
    * <p>病毒识别检测结论。</p><p>枚举值：</p><ul><li>0：未知（检测失败或超时）</li><li>1：命中违规</li><li>2：无违规</li></ul>
    */
    @SerializedName("ResultCode")
    @Expose
    private Long ResultCode;

    /**
    * <p>插件包检测出的病毒名称</p>
    */
    @SerializedName("VirusName")
    @Expose
    private String VirusName;

    /**
     * Get <p>病毒识别检测结论。</p><p>枚举值：</p><ul><li>0：未知（检测失败或超时）</li><li>1：命中违规</li><li>2：无违规</li></ul> 
     * @return ResultCode <p>病毒识别检测结论。</p><p>枚举值：</p><ul><li>0：未知（检测失败或超时）</li><li>1：命中违规</li><li>2：无违规</li></ul>
     */
    public Long getResultCode() {
        return this.ResultCode;
    }

    /**
     * Set <p>病毒识别检测结论。</p><p>枚举值：</p><ul><li>0：未知（检测失败或超时）</li><li>1：命中违规</li><li>2：无违规</li></ul>
     * @param ResultCode <p>病毒识别检测结论。</p><p>枚举值：</p><ul><li>0：未知（检测失败或超时）</li><li>1：命中违规</li><li>2：无违规</li></ul>
     */
    public void setResultCode(Long ResultCode) {
        this.ResultCode = ResultCode;
    }

    /**
     * Get <p>插件包检测出的病毒名称</p> 
     * @return VirusName <p>插件包检测出的病毒名称</p>
     */
    public String getVirusName() {
        return this.VirusName;
    }

    /**
     * Set <p>插件包检测出的病毒名称</p>
     * @param VirusName <p>插件包检测出的病毒名称</p>
     */
    public void setVirusName(String VirusName) {
        this.VirusName = VirusName;
    }

    public SkillVirusDetectionResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SkillVirusDetectionResult(SkillVirusDetectionResult source) {
        if (source.ResultCode != null) {
            this.ResultCode = new Long(source.ResultCode);
        }
        if (source.VirusName != null) {
            this.VirusName = new String(source.VirusName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ResultCode", this.ResultCode);
        this.setParamSimple(map, prefix + "VirusName", this.VirusName);

    }
}

