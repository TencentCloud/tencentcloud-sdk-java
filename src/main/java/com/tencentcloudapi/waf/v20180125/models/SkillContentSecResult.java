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

public class SkillContentSecResult extends AbstractModel {

    /**
    * <p>内容安全检测结论。</p><p>枚举值：</p><ul><li>0：未知（检测失败或超时）</li><li>1：命中违规</li><li>2：无违规</li></ul>
    */
    @SerializedName("ResultCode")
    @Expose
    private Long ResultCode;

    /**
    * <p>内容安全检测标签。</p><p>枚举值：</p><ul><li>1：社会</li><li>2：违法（含翻墙代理工具）</li><li>3：色情</li><li>4：其他违规</li><li>5：欺诈</li><li>6：广告</li><li>p：政治</li></ul>
    */
    @SerializedName("ResultLabel")
    @Expose
    private String ResultLabel;

    /**
     * Get <p>内容安全检测结论。</p><p>枚举值：</p><ul><li>0：未知（检测失败或超时）</li><li>1：命中违规</li><li>2：无违规</li></ul> 
     * @return ResultCode <p>内容安全检测结论。</p><p>枚举值：</p><ul><li>0：未知（检测失败或超时）</li><li>1：命中违规</li><li>2：无违规</li></ul>
     */
    public Long getResultCode() {
        return this.ResultCode;
    }

    /**
     * Set <p>内容安全检测结论。</p><p>枚举值：</p><ul><li>0：未知（检测失败或超时）</li><li>1：命中违规</li><li>2：无违规</li></ul>
     * @param ResultCode <p>内容安全检测结论。</p><p>枚举值：</p><ul><li>0：未知（检测失败或超时）</li><li>1：命中违规</li><li>2：无违规</li></ul>
     */
    public void setResultCode(Long ResultCode) {
        this.ResultCode = ResultCode;
    }

    /**
     * Get <p>内容安全检测标签。</p><p>枚举值：</p><ul><li>1：社会</li><li>2：违法（含翻墙代理工具）</li><li>3：色情</li><li>4：其他违规</li><li>5：欺诈</li><li>6：广告</li><li>p：政治</li></ul> 
     * @return ResultLabel <p>内容安全检测标签。</p><p>枚举值：</p><ul><li>1：社会</li><li>2：违法（含翻墙代理工具）</li><li>3：色情</li><li>4：其他违规</li><li>5：欺诈</li><li>6：广告</li><li>p：政治</li></ul>
     */
    public String getResultLabel() {
        return this.ResultLabel;
    }

    /**
     * Set <p>内容安全检测标签。</p><p>枚举值：</p><ul><li>1：社会</li><li>2：违法（含翻墙代理工具）</li><li>3：色情</li><li>4：其他违规</li><li>5：欺诈</li><li>6：广告</li><li>p：政治</li></ul>
     * @param ResultLabel <p>内容安全检测标签。</p><p>枚举值：</p><ul><li>1：社会</li><li>2：违法（含翻墙代理工具）</li><li>3：色情</li><li>4：其他违规</li><li>5：欺诈</li><li>6：广告</li><li>p：政治</li></ul>
     */
    public void setResultLabel(String ResultLabel) {
        this.ResultLabel = ResultLabel;
    }

    public SkillContentSecResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SkillContentSecResult(SkillContentSecResult source) {
        if (source.ResultCode != null) {
            this.ResultCode = new Long(source.ResultCode);
        }
        if (source.ResultLabel != null) {
            this.ResultLabel = new String(source.ResultLabel);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ResultCode", this.ResultCode);
        this.setParamSimple(map, prefix + "ResultLabel", this.ResultLabel);

    }
}

