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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CNAPIGwCreateCommonResult extends AbstractModel {

    /**
    * <p>对应的id 值</p>
    */
    @SerializedName("ID")
    @Expose
    private String ID;

    /**
    * <p>是否成功</p>
    */
    @SerializedName("Success")
    @Expose
    private Boolean Success;

    /**
    * <p>数据库来源创建/修改时的连通性复测结果</p>
    */
    @SerializedName("Probe")
    @Expose
    private AIGWAISourceProbeInfo Probe;

    /**
     * Get <p>对应的id 值</p> 
     * @return ID <p>对应的id 值</p>
     */
    public String getID() {
        return this.ID;
    }

    /**
     * Set <p>对应的id 值</p>
     * @param ID <p>对应的id 值</p>
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Get <p>是否成功</p> 
     * @return Success <p>是否成功</p>
     */
    public Boolean getSuccess() {
        return this.Success;
    }

    /**
     * Set <p>是否成功</p>
     * @param Success <p>是否成功</p>
     */
    public void setSuccess(Boolean Success) {
        this.Success = Success;
    }

    /**
     * Get <p>数据库来源创建/修改时的连通性复测结果</p> 
     * @return Probe <p>数据库来源创建/修改时的连通性复测结果</p>
     */
    public AIGWAISourceProbeInfo getProbe() {
        return this.Probe;
    }

    /**
     * Set <p>数据库来源创建/修改时的连通性复测结果</p>
     * @param Probe <p>数据库来源创建/修改时的连通性复测结果</p>
     */
    public void setProbe(AIGWAISourceProbeInfo Probe) {
        this.Probe = Probe;
    }

    public CNAPIGwCreateCommonResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CNAPIGwCreateCommonResult(CNAPIGwCreateCommonResult source) {
        if (source.ID != null) {
            this.ID = new String(source.ID);
        }
        if (source.Success != null) {
            this.Success = new Boolean(source.Success);
        }
        if (source.Probe != null) {
            this.Probe = new AIGWAISourceProbeInfo(source.Probe);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ID", this.ID);
        this.setParamSimple(map, prefix + "Success", this.Success);
        this.setParamObj(map, prefix + "Probe.", this.Probe);

    }
}

