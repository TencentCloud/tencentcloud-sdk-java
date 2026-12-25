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

public class PrecheckResult extends AbstractModel {

    /**
    * <p>CVM节点ID</p>
    */
    @SerializedName("CVMInstanceId")
    @Expose
    private String CVMInstanceId;

    /**
    * <p>是否能被纳管，为true时RejectedInfo为空，为false的时候需要展示RejectedInfo中的信息</p>
    */
    @SerializedName("Valid")
    @Expose
    private Boolean Valid;

    /**
    * <p>被拒绝纳管的原因</p>
    */
    @SerializedName("RejectedInfo")
    @Expose
    private RejectedInfo [] RejectedInfo;

    /**
     * Get <p>CVM节点ID</p> 
     * @return CVMInstanceId <p>CVM节点ID</p>
     */
    public String getCVMInstanceId() {
        return this.CVMInstanceId;
    }

    /**
     * Set <p>CVM节点ID</p>
     * @param CVMInstanceId <p>CVM节点ID</p>
     */
    public void setCVMInstanceId(String CVMInstanceId) {
        this.CVMInstanceId = CVMInstanceId;
    }

    /**
     * Get <p>是否能被纳管，为true时RejectedInfo为空，为false的时候需要展示RejectedInfo中的信息</p> 
     * @return Valid <p>是否能被纳管，为true时RejectedInfo为空，为false的时候需要展示RejectedInfo中的信息</p>
     */
    public Boolean getValid() {
        return this.Valid;
    }

    /**
     * Set <p>是否能被纳管，为true时RejectedInfo为空，为false的时候需要展示RejectedInfo中的信息</p>
     * @param Valid <p>是否能被纳管，为true时RejectedInfo为空，为false的时候需要展示RejectedInfo中的信息</p>
     */
    public void setValid(Boolean Valid) {
        this.Valid = Valid;
    }

    /**
     * Get <p>被拒绝纳管的原因</p> 
     * @return RejectedInfo <p>被拒绝纳管的原因</p>
     */
    public RejectedInfo [] getRejectedInfo() {
        return this.RejectedInfo;
    }

    /**
     * Set <p>被拒绝纳管的原因</p>
     * @param RejectedInfo <p>被拒绝纳管的原因</p>
     */
    public void setRejectedInfo(RejectedInfo [] RejectedInfo) {
        this.RejectedInfo = RejectedInfo;
    }

    public PrecheckResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PrecheckResult(PrecheckResult source) {
        if (source.CVMInstanceId != null) {
            this.CVMInstanceId = new String(source.CVMInstanceId);
        }
        if (source.Valid != null) {
            this.Valid = new Boolean(source.Valid);
        }
        if (source.RejectedInfo != null) {
            this.RejectedInfo = new RejectedInfo[source.RejectedInfo.length];
            for (int i = 0; i < source.RejectedInfo.length; i++) {
                this.RejectedInfo[i] = new RejectedInfo(source.RejectedInfo[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CVMInstanceId", this.CVMInstanceId);
        this.setParamSimple(map, prefix + "Valid", this.Valid);
        this.setParamArrayObj(map, prefix + "RejectedInfo.", this.RejectedInfo);

    }
}

