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

public class ModifyAgentRunModePolicyRequest extends AbstractModel {

    /**
    * <p>集团账号的成员id</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>自定义运行参数；省略不更新</p>
    */
    @SerializedName("CustomPolicy")
    @Expose
    private CsipRunModeCustomPolicyInput CustomPolicy;

    /**
    * <p>添加到安全优先的机器 实例 ID</p>
    */
    @SerializedName("AddAdvanceModeInstanceIDs")
    @Expose
    private String [] AddAdvanceModeInstanceIDs;

    /**
    * <p>从安全优先移除的机器 实例 ID</p>
    */
    @SerializedName("DelAdvanceModeInstanceIDs")
    @Expose
    private String [] DelAdvanceModeInstanceIDs;

    /**
    * <p>添加到自定义的机器 实例 ID</p>
    */
    @SerializedName("AddCustomModeInstanceIDs")
    @Expose
    private String [] AddCustomModeInstanceIDs;

    /**
    * <p>从自定义移除的机器 实例 ID</p>
    */
    @SerializedName("DelCustomModeInstanceIDs")
    @Expose
    private String [] DelCustomModeInstanceIDs;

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
     * Get <p>自定义运行参数；省略不更新</p> 
     * @return CustomPolicy <p>自定义运行参数；省略不更新</p>
     */
    public CsipRunModeCustomPolicyInput getCustomPolicy() {
        return this.CustomPolicy;
    }

    /**
     * Set <p>自定义运行参数；省略不更新</p>
     * @param CustomPolicy <p>自定义运行参数；省略不更新</p>
     */
    public void setCustomPolicy(CsipRunModeCustomPolicyInput CustomPolicy) {
        this.CustomPolicy = CustomPolicy;
    }

    /**
     * Get <p>添加到安全优先的机器 实例 ID</p> 
     * @return AddAdvanceModeInstanceIDs <p>添加到安全优先的机器 实例 ID</p>
     */
    public String [] getAddAdvanceModeInstanceIDs() {
        return this.AddAdvanceModeInstanceIDs;
    }

    /**
     * Set <p>添加到安全优先的机器 实例 ID</p>
     * @param AddAdvanceModeInstanceIDs <p>添加到安全优先的机器 实例 ID</p>
     */
    public void setAddAdvanceModeInstanceIDs(String [] AddAdvanceModeInstanceIDs) {
        this.AddAdvanceModeInstanceIDs = AddAdvanceModeInstanceIDs;
    }

    /**
     * Get <p>从安全优先移除的机器 实例 ID</p> 
     * @return DelAdvanceModeInstanceIDs <p>从安全优先移除的机器 实例 ID</p>
     */
    public String [] getDelAdvanceModeInstanceIDs() {
        return this.DelAdvanceModeInstanceIDs;
    }

    /**
     * Set <p>从安全优先移除的机器 实例 ID</p>
     * @param DelAdvanceModeInstanceIDs <p>从安全优先移除的机器 实例 ID</p>
     */
    public void setDelAdvanceModeInstanceIDs(String [] DelAdvanceModeInstanceIDs) {
        this.DelAdvanceModeInstanceIDs = DelAdvanceModeInstanceIDs;
    }

    /**
     * Get <p>添加到自定义的机器 实例 ID</p> 
     * @return AddCustomModeInstanceIDs <p>添加到自定义的机器 实例 ID</p>
     */
    public String [] getAddCustomModeInstanceIDs() {
        return this.AddCustomModeInstanceIDs;
    }

    /**
     * Set <p>添加到自定义的机器 实例 ID</p>
     * @param AddCustomModeInstanceIDs <p>添加到自定义的机器 实例 ID</p>
     */
    public void setAddCustomModeInstanceIDs(String [] AddCustomModeInstanceIDs) {
        this.AddCustomModeInstanceIDs = AddCustomModeInstanceIDs;
    }

    /**
     * Get <p>从自定义移除的机器 实例 ID</p> 
     * @return DelCustomModeInstanceIDs <p>从自定义移除的机器 实例 ID</p>
     */
    public String [] getDelCustomModeInstanceIDs() {
        return this.DelCustomModeInstanceIDs;
    }

    /**
     * Set <p>从自定义移除的机器 实例 ID</p>
     * @param DelCustomModeInstanceIDs <p>从自定义移除的机器 实例 ID</p>
     */
    public void setDelCustomModeInstanceIDs(String [] DelCustomModeInstanceIDs) {
        this.DelCustomModeInstanceIDs = DelCustomModeInstanceIDs;
    }

    public ModifyAgentRunModePolicyRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyAgentRunModePolicyRequest(ModifyAgentRunModePolicyRequest source) {
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.CustomPolicy != null) {
            this.CustomPolicy = new CsipRunModeCustomPolicyInput(source.CustomPolicy);
        }
        if (source.AddAdvanceModeInstanceIDs != null) {
            this.AddAdvanceModeInstanceIDs = new String[source.AddAdvanceModeInstanceIDs.length];
            for (int i = 0; i < source.AddAdvanceModeInstanceIDs.length; i++) {
                this.AddAdvanceModeInstanceIDs[i] = new String(source.AddAdvanceModeInstanceIDs[i]);
            }
        }
        if (source.DelAdvanceModeInstanceIDs != null) {
            this.DelAdvanceModeInstanceIDs = new String[source.DelAdvanceModeInstanceIDs.length];
            for (int i = 0; i < source.DelAdvanceModeInstanceIDs.length; i++) {
                this.DelAdvanceModeInstanceIDs[i] = new String(source.DelAdvanceModeInstanceIDs[i]);
            }
        }
        if (source.AddCustomModeInstanceIDs != null) {
            this.AddCustomModeInstanceIDs = new String[source.AddCustomModeInstanceIDs.length];
            for (int i = 0; i < source.AddCustomModeInstanceIDs.length; i++) {
                this.AddCustomModeInstanceIDs[i] = new String(source.AddCustomModeInstanceIDs[i]);
            }
        }
        if (source.DelCustomModeInstanceIDs != null) {
            this.DelCustomModeInstanceIDs = new String[source.DelCustomModeInstanceIDs.length];
            for (int i = 0; i < source.DelCustomModeInstanceIDs.length; i++) {
                this.DelCustomModeInstanceIDs[i] = new String(source.DelCustomModeInstanceIDs[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamObj(map, prefix + "CustomPolicy.", this.CustomPolicy);
        this.setParamArraySimple(map, prefix + "AddAdvanceModeInstanceIDs.", this.AddAdvanceModeInstanceIDs);
        this.setParamArraySimple(map, prefix + "DelAdvanceModeInstanceIDs.", this.DelAdvanceModeInstanceIDs);
        this.setParamArraySimple(map, prefix + "AddCustomModeInstanceIDs.", this.AddCustomModeInstanceIDs);
        this.setParamArraySimple(map, prefix + "DelCustomModeInstanceIDs.", this.DelCustomModeInstanceIDs);

    }
}

