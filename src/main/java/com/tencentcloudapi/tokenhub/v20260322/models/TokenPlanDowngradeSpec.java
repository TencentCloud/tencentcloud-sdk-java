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
package com.tencentcloudapi.tokenhub.v20260322.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class TokenPlanDowngradeSpec extends AbstractModel {

    /**
    * <p>是否可降配</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * <p>最低可降配（步长归整后）的套餐规格，不可降配时为 0。套餐类型为专业套餐（enterprise），单位取值为积分；轻享套餐（enterprise-auto），单位取值为 tokens。</p>
    */
    @SerializedName("MinDowngradeSpec")
    @Expose
    private Long MinDowngradeSpec;

    /**
    * <p>降配预检结果原因说明</p>
    */
    @SerializedName("Message")
    @Expose
    private String Message;

    /**
    * <p>不可降配原因码列表</p>
    */
    @SerializedName("ReasonCodes")
    @Expose
    private Long [] ReasonCodes;

    /**
     * Get <p>是否可降配</p> 
     * @return Enabled <p>是否可降配</p>
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>是否可降配</p>
     * @param Enabled <p>是否可降配</p>
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get <p>最低可降配（步长归整后）的套餐规格，不可降配时为 0。套餐类型为专业套餐（enterprise），单位取值为积分；轻享套餐（enterprise-auto），单位取值为 tokens。</p> 
     * @return MinDowngradeSpec <p>最低可降配（步长归整后）的套餐规格，不可降配时为 0。套餐类型为专业套餐（enterprise），单位取值为积分；轻享套餐（enterprise-auto），单位取值为 tokens。</p>
     */
    public Long getMinDowngradeSpec() {
        return this.MinDowngradeSpec;
    }

    /**
     * Set <p>最低可降配（步长归整后）的套餐规格，不可降配时为 0。套餐类型为专业套餐（enterprise），单位取值为积分；轻享套餐（enterprise-auto），单位取值为 tokens。</p>
     * @param MinDowngradeSpec <p>最低可降配（步长归整后）的套餐规格，不可降配时为 0。套餐类型为专业套餐（enterprise），单位取值为积分；轻享套餐（enterprise-auto），单位取值为 tokens。</p>
     */
    public void setMinDowngradeSpec(Long MinDowngradeSpec) {
        this.MinDowngradeSpec = MinDowngradeSpec;
    }

    /**
     * Get <p>降配预检结果原因说明</p> 
     * @return Message <p>降配预检结果原因说明</p>
     */
    public String getMessage() {
        return this.Message;
    }

    /**
     * Set <p>降配预检结果原因说明</p>
     * @param Message <p>降配预检结果原因说明</p>
     */
    public void setMessage(String Message) {
        this.Message = Message;
    }

    /**
     * Get <p>不可降配原因码列表</p> 
     * @return ReasonCodes <p>不可降配原因码列表</p>
     */
    public Long [] getReasonCodes() {
        return this.ReasonCodes;
    }

    /**
     * Set <p>不可降配原因码列表</p>
     * @param ReasonCodes <p>不可降配原因码列表</p>
     */
    public void setReasonCodes(Long [] ReasonCodes) {
        this.ReasonCodes = ReasonCodes;
    }

    public TokenPlanDowngradeSpec() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TokenPlanDowngradeSpec(TokenPlanDowngradeSpec source) {
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.MinDowngradeSpec != null) {
            this.MinDowngradeSpec = new Long(source.MinDowngradeSpec);
        }
        if (source.Message != null) {
            this.Message = new String(source.Message);
        }
        if (source.ReasonCodes != null) {
            this.ReasonCodes = new Long[source.ReasonCodes.length];
            for (int i = 0; i < source.ReasonCodes.length; i++) {
                this.ReasonCodes[i] = new Long(source.ReasonCodes[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamSimple(map, prefix + "MinDowngradeSpec", this.MinDowngradeSpec);
        this.setParamSimple(map, prefix + "Message", this.Message);
        this.setParamArraySimple(map, prefix + "ReasonCodes.", this.ReasonCodes);

    }
}

