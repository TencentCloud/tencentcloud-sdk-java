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

public class DescribeAgentRunModePolicyRequest extends AbstractModel {

    /**
    * <p>集团账号的成员id</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>安全优先偏移量，默认 0</p>
    */
    @SerializedName("AdvanceOffset")
    @Expose
    private Long AdvanceOffset;

    /**
    * <p>安全优先分页大小，默认 20，最大 100</p>
    */
    @SerializedName("AdvanceLimit")
    @Expose
    private Long AdvanceLimit;

    /**
    * <p>按安全优先机器的实例 ID、实例名、内网 IP 或公网 IP 模糊搜索</p>
    */
    @SerializedName("AdvanceKeyword")
    @Expose
    private String AdvanceKeyword;

    /**
    * <p>自定义偏移量，默认 0</p>
    */
    @SerializedName("CustomOffset")
    @Expose
    private Long CustomOffset;

    /**
    * <p>自定义分页大小，默认 20，最大 100</p>
    */
    @SerializedName("CustomLimit")
    @Expose
    private Long CustomLimit;

    /**
    * <p>按自定义机器的实例 ID、实例名、内网 IP 或公网 IP 模糊搜索</p>
    */
    @SerializedName("CustomKeyword")
    @Expose
    private String CustomKeyword;

    /**
    * <p>业务优先偏移量，默认 0</p>
    */
    @SerializedName("BasicOffset")
    @Expose
    private Long BasicOffset;

    /**
    * <p>业务优先页大小，默认 20，最大 100</p>
    */
    @SerializedName("BasicLimit")
    @Expose
    private Long BasicLimit;

    /**
    * <p>过滤条件数组（多个 Filter 间是 AND 关系；同 Filter 多 Values 是 OR 关系）</p>
    */
    @SerializedName("BasicFilters")
    @Expose
    private Filters [] BasicFilters;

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
     * Get <p>安全优先偏移量，默认 0</p> 
     * @return AdvanceOffset <p>安全优先偏移量，默认 0</p>
     */
    public Long getAdvanceOffset() {
        return this.AdvanceOffset;
    }

    /**
     * Set <p>安全优先偏移量，默认 0</p>
     * @param AdvanceOffset <p>安全优先偏移量，默认 0</p>
     */
    public void setAdvanceOffset(Long AdvanceOffset) {
        this.AdvanceOffset = AdvanceOffset;
    }

    /**
     * Get <p>安全优先分页大小，默认 20，最大 100</p> 
     * @return AdvanceLimit <p>安全优先分页大小，默认 20，最大 100</p>
     */
    public Long getAdvanceLimit() {
        return this.AdvanceLimit;
    }

    /**
     * Set <p>安全优先分页大小，默认 20，最大 100</p>
     * @param AdvanceLimit <p>安全优先分页大小，默认 20，最大 100</p>
     */
    public void setAdvanceLimit(Long AdvanceLimit) {
        this.AdvanceLimit = AdvanceLimit;
    }

    /**
     * Get <p>按安全优先机器的实例 ID、实例名、内网 IP 或公网 IP 模糊搜索</p> 
     * @return AdvanceKeyword <p>按安全优先机器的实例 ID、实例名、内网 IP 或公网 IP 模糊搜索</p>
     */
    public String getAdvanceKeyword() {
        return this.AdvanceKeyword;
    }

    /**
     * Set <p>按安全优先机器的实例 ID、实例名、内网 IP 或公网 IP 模糊搜索</p>
     * @param AdvanceKeyword <p>按安全优先机器的实例 ID、实例名、内网 IP 或公网 IP 模糊搜索</p>
     */
    public void setAdvanceKeyword(String AdvanceKeyword) {
        this.AdvanceKeyword = AdvanceKeyword;
    }

    /**
     * Get <p>自定义偏移量，默认 0</p> 
     * @return CustomOffset <p>自定义偏移量，默认 0</p>
     */
    public Long getCustomOffset() {
        return this.CustomOffset;
    }

    /**
     * Set <p>自定义偏移量，默认 0</p>
     * @param CustomOffset <p>自定义偏移量，默认 0</p>
     */
    public void setCustomOffset(Long CustomOffset) {
        this.CustomOffset = CustomOffset;
    }

    /**
     * Get <p>自定义分页大小，默认 20，最大 100</p> 
     * @return CustomLimit <p>自定义分页大小，默认 20，最大 100</p>
     */
    public Long getCustomLimit() {
        return this.CustomLimit;
    }

    /**
     * Set <p>自定义分页大小，默认 20，最大 100</p>
     * @param CustomLimit <p>自定义分页大小，默认 20，最大 100</p>
     */
    public void setCustomLimit(Long CustomLimit) {
        this.CustomLimit = CustomLimit;
    }

    /**
     * Get <p>按自定义机器的实例 ID、实例名、内网 IP 或公网 IP 模糊搜索</p> 
     * @return CustomKeyword <p>按自定义机器的实例 ID、实例名、内网 IP 或公网 IP 模糊搜索</p>
     */
    public String getCustomKeyword() {
        return this.CustomKeyword;
    }

    /**
     * Set <p>按自定义机器的实例 ID、实例名、内网 IP 或公网 IP 模糊搜索</p>
     * @param CustomKeyword <p>按自定义机器的实例 ID、实例名、内网 IP 或公网 IP 模糊搜索</p>
     */
    public void setCustomKeyword(String CustomKeyword) {
        this.CustomKeyword = CustomKeyword;
    }

    /**
     * Get <p>业务优先偏移量，默认 0</p> 
     * @return BasicOffset <p>业务优先偏移量，默认 0</p>
     */
    public Long getBasicOffset() {
        return this.BasicOffset;
    }

    /**
     * Set <p>业务优先偏移量，默认 0</p>
     * @param BasicOffset <p>业务优先偏移量，默认 0</p>
     */
    public void setBasicOffset(Long BasicOffset) {
        this.BasicOffset = BasicOffset;
    }

    /**
     * Get <p>业务优先页大小，默认 20，最大 100</p> 
     * @return BasicLimit <p>业务优先页大小，默认 20，最大 100</p>
     */
    public Long getBasicLimit() {
        return this.BasicLimit;
    }

    /**
     * Set <p>业务优先页大小，默认 20，最大 100</p>
     * @param BasicLimit <p>业务优先页大小，默认 20，最大 100</p>
     */
    public void setBasicLimit(Long BasicLimit) {
        this.BasicLimit = BasicLimit;
    }

    /**
     * Get <p>过滤条件数组（多个 Filter 间是 AND 关系；同 Filter 多 Values 是 OR 关系）</p> 
     * @return BasicFilters <p>过滤条件数组（多个 Filter 间是 AND 关系；同 Filter 多 Values 是 OR 关系）</p>
     */
    public Filters [] getBasicFilters() {
        return this.BasicFilters;
    }

    /**
     * Set <p>过滤条件数组（多个 Filter 间是 AND 关系；同 Filter 多 Values 是 OR 关系）</p>
     * @param BasicFilters <p>过滤条件数组（多个 Filter 间是 AND 关系；同 Filter 多 Values 是 OR 关系）</p>
     */
    public void setBasicFilters(Filters [] BasicFilters) {
        this.BasicFilters = BasicFilters;
    }

    public DescribeAgentRunModePolicyRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAgentRunModePolicyRequest(DescribeAgentRunModePolicyRequest source) {
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.AdvanceOffset != null) {
            this.AdvanceOffset = new Long(source.AdvanceOffset);
        }
        if (source.AdvanceLimit != null) {
            this.AdvanceLimit = new Long(source.AdvanceLimit);
        }
        if (source.AdvanceKeyword != null) {
            this.AdvanceKeyword = new String(source.AdvanceKeyword);
        }
        if (source.CustomOffset != null) {
            this.CustomOffset = new Long(source.CustomOffset);
        }
        if (source.CustomLimit != null) {
            this.CustomLimit = new Long(source.CustomLimit);
        }
        if (source.CustomKeyword != null) {
            this.CustomKeyword = new String(source.CustomKeyword);
        }
        if (source.BasicOffset != null) {
            this.BasicOffset = new Long(source.BasicOffset);
        }
        if (source.BasicLimit != null) {
            this.BasicLimit = new Long(source.BasicLimit);
        }
        if (source.BasicFilters != null) {
            this.BasicFilters = new Filters[source.BasicFilters.length];
            for (int i = 0; i < source.BasicFilters.length; i++) {
                this.BasicFilters[i] = new Filters(source.BasicFilters[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamSimple(map, prefix + "AdvanceOffset", this.AdvanceOffset);
        this.setParamSimple(map, prefix + "AdvanceLimit", this.AdvanceLimit);
        this.setParamSimple(map, prefix + "AdvanceKeyword", this.AdvanceKeyword);
        this.setParamSimple(map, prefix + "CustomOffset", this.CustomOffset);
        this.setParamSimple(map, prefix + "CustomLimit", this.CustomLimit);
        this.setParamSimple(map, prefix + "CustomKeyword", this.CustomKeyword);
        this.setParamSimple(map, prefix + "BasicOffset", this.BasicOffset);
        this.setParamSimple(map, prefix + "BasicLimit", this.BasicLimit);
        this.setParamArrayObj(map, prefix + "BasicFilters.", this.BasicFilters);

    }
}

