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

public class SkillLinkSecResult extends AbstractModel {

    /**
    * <p>链接安全检测结论。</p><p>枚举值：</p><ul><li>0：未知（检测失败或超时）</li><li>1：命中违规</li><li>2：无违规</li></ul>
    */
    @SerializedName("ResultCode")
    @Expose
    private Long ResultCode;

    /**
    * <p>链接推广违规标签。</p><p>枚举值：</p><ul><li>1：钓鱼欺诈</li><li>2：信息欺诈</li><li>3：虚假广告</li><li>4：恶意程序</li><li>5：博彩赌博</li><li>6：色情内容</li><li>7：垃圾信息</li><li>8：非法内容</li></ul>
    */
    @SerializedName("ResultType")
    @Expose
    private Long ResultType;

    /**
    * <p>本次送检的链接</p>
    */
    @SerializedName("Url")
    @Expose
    private String Url;

    /**
     * Get <p>链接安全检测结论。</p><p>枚举值：</p><ul><li>0：未知（检测失败或超时）</li><li>1：命中违规</li><li>2：无违规</li></ul> 
     * @return ResultCode <p>链接安全检测结论。</p><p>枚举值：</p><ul><li>0：未知（检测失败或超时）</li><li>1：命中违规</li><li>2：无违规</li></ul>
     */
    public Long getResultCode() {
        return this.ResultCode;
    }

    /**
     * Set <p>链接安全检测结论。</p><p>枚举值：</p><ul><li>0：未知（检测失败或超时）</li><li>1：命中违规</li><li>2：无违规</li></ul>
     * @param ResultCode <p>链接安全检测结论。</p><p>枚举值：</p><ul><li>0：未知（检测失败或超时）</li><li>1：命中违规</li><li>2：无违规</li></ul>
     */
    public void setResultCode(Long ResultCode) {
        this.ResultCode = ResultCode;
    }

    /**
     * Get <p>链接推广违规标签。</p><p>枚举值：</p><ul><li>1：钓鱼欺诈</li><li>2：信息欺诈</li><li>3：虚假广告</li><li>4：恶意程序</li><li>5：博彩赌博</li><li>6：色情内容</li><li>7：垃圾信息</li><li>8：非法内容</li></ul> 
     * @return ResultType <p>链接推广违规标签。</p><p>枚举值：</p><ul><li>1：钓鱼欺诈</li><li>2：信息欺诈</li><li>3：虚假广告</li><li>4：恶意程序</li><li>5：博彩赌博</li><li>6：色情内容</li><li>7：垃圾信息</li><li>8：非法内容</li></ul>
     */
    public Long getResultType() {
        return this.ResultType;
    }

    /**
     * Set <p>链接推广违规标签。</p><p>枚举值：</p><ul><li>1：钓鱼欺诈</li><li>2：信息欺诈</li><li>3：虚假广告</li><li>4：恶意程序</li><li>5：博彩赌博</li><li>6：色情内容</li><li>7：垃圾信息</li><li>8：非法内容</li></ul>
     * @param ResultType <p>链接推广违规标签。</p><p>枚举值：</p><ul><li>1：钓鱼欺诈</li><li>2：信息欺诈</li><li>3：虚假广告</li><li>4：恶意程序</li><li>5：博彩赌博</li><li>6：色情内容</li><li>7：垃圾信息</li><li>8：非法内容</li></ul>
     */
    public void setResultType(Long ResultType) {
        this.ResultType = ResultType;
    }

    /**
     * Get <p>本次送检的链接</p> 
     * @return Url <p>本次送检的链接</p>
     */
    public String getUrl() {
        return this.Url;
    }

    /**
     * Set <p>本次送检的链接</p>
     * @param Url <p>本次送检的链接</p>
     */
    public void setUrl(String Url) {
        this.Url = Url;
    }

    public SkillLinkSecResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SkillLinkSecResult(SkillLinkSecResult source) {
        if (source.ResultCode != null) {
            this.ResultCode = new Long(source.ResultCode);
        }
        if (source.ResultType != null) {
            this.ResultType = new Long(source.ResultType);
        }
        if (source.Url != null) {
            this.Url = new String(source.Url);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ResultCode", this.ResultCode);
        this.setParamSimple(map, prefix + "ResultType", this.ResultType);
        this.setParamSimple(map, prefix + "Url", this.Url);

    }
}

