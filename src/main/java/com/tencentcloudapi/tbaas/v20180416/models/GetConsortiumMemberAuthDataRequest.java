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
package com.tencentcloudapi.tbaas.v20180416.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class GetConsortiumMemberAuthDataRequest extends AbstractModel {

    /**
    * <p>模块名</p>
    */
    @SerializedName("Module")
    @Expose
    private String Module;

    /**
    * <p>操作名</p>
    */
    @SerializedName("Operation")
    @Expose
    private String Operation;

    /**
    * <p>成员账号ID</p>
    */
    @SerializedName("MemberUin")
    @Expose
    private String MemberUin;

    /**
    * <p>成员APPID</p>
    */
    @SerializedName("MemberAppId")
    @Expose
    private String MemberAppId;

    /**
     * Get <p>模块名</p> 
     * @return Module <p>模块名</p>
     */
    public String getModule() {
        return this.Module;
    }

    /**
     * Set <p>模块名</p>
     * @param Module <p>模块名</p>
     */
    public void setModule(String Module) {
        this.Module = Module;
    }

    /**
     * Get <p>操作名</p> 
     * @return Operation <p>操作名</p>
     */
    public String getOperation() {
        return this.Operation;
    }

    /**
     * Set <p>操作名</p>
     * @param Operation <p>操作名</p>
     */
    public void setOperation(String Operation) {
        this.Operation = Operation;
    }

    /**
     * Get <p>成员账号ID</p> 
     * @return MemberUin <p>成员账号ID</p>
     */
    public String getMemberUin() {
        return this.MemberUin;
    }

    /**
     * Set <p>成员账号ID</p>
     * @param MemberUin <p>成员账号ID</p>
     */
    public void setMemberUin(String MemberUin) {
        this.MemberUin = MemberUin;
    }

    /**
     * Get <p>成员APPID</p> 
     * @return MemberAppId <p>成员APPID</p>
     */
    public String getMemberAppId() {
        return this.MemberAppId;
    }

    /**
     * Set <p>成员APPID</p>
     * @param MemberAppId <p>成员APPID</p>
     */
    public void setMemberAppId(String MemberAppId) {
        this.MemberAppId = MemberAppId;
    }

    public GetConsortiumMemberAuthDataRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetConsortiumMemberAuthDataRequest(GetConsortiumMemberAuthDataRequest source) {
        if (source.Module != null) {
            this.Module = new String(source.Module);
        }
        if (source.Operation != null) {
            this.Operation = new String(source.Operation);
        }
        if (source.MemberUin != null) {
            this.MemberUin = new String(source.MemberUin);
        }
        if (source.MemberAppId != null) {
            this.MemberAppId = new String(source.MemberAppId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Module", this.Module);
        this.setParamSimple(map, prefix + "Operation", this.Operation);
        this.setParamSimple(map, prefix + "MemberUin", this.MemberUin);
        this.setParamSimple(map, prefix + "MemberAppId", this.MemberAppId);

    }
}

