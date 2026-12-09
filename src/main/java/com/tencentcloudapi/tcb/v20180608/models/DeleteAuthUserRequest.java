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
package com.tencentcloudapi.tcb.v20180608.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DeleteAuthUserRequest extends AbstractModel {

    /**
    * <p>环境id</p>
    */
    @SerializedName("EnvId")
    @Expose
    private String EnvId;

    /**
    * <p>单个用户UUID(与Ids二选一)</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>批量用户UUID(与Id二选一)。最多支持 100 个。</p>
    */
    @SerializedName("Ids")
    @Expose
    private String [] Ids;

    /**
    * <p>是否软删除(保留用户行，清凭证)</p>
    */
    @SerializedName("ShouldSoftDelete")
    @Expose
    private Boolean ShouldSoftDelete;

    /**
     * Get <p>环境id</p> 
     * @return EnvId <p>环境id</p>
     */
    public String getEnvId() {
        return this.EnvId;
    }

    /**
     * Set <p>环境id</p>
     * @param EnvId <p>环境id</p>
     */
    public void setEnvId(String EnvId) {
        this.EnvId = EnvId;
    }

    /**
     * Get <p>单个用户UUID(与Ids二选一)</p> 
     * @return Id <p>单个用户UUID(与Ids二选一)</p>
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>单个用户UUID(与Ids二选一)</p>
     * @param Id <p>单个用户UUID(与Ids二选一)</p>
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>批量用户UUID(与Id二选一)。最多支持 100 个。</p> 
     * @return Ids <p>批量用户UUID(与Id二选一)。最多支持 100 个。</p>
     */
    public String [] getIds() {
        return this.Ids;
    }

    /**
     * Set <p>批量用户UUID(与Id二选一)。最多支持 100 个。</p>
     * @param Ids <p>批量用户UUID(与Id二选一)。最多支持 100 个。</p>
     */
    public void setIds(String [] Ids) {
        this.Ids = Ids;
    }

    /**
     * Get <p>是否软删除(保留用户行，清凭证)</p> 
     * @return ShouldSoftDelete <p>是否软删除(保留用户行，清凭证)</p>
     */
    public Boolean getShouldSoftDelete() {
        return this.ShouldSoftDelete;
    }

    /**
     * Set <p>是否软删除(保留用户行，清凭证)</p>
     * @param ShouldSoftDelete <p>是否软删除(保留用户行，清凭证)</p>
     */
    public void setShouldSoftDelete(Boolean ShouldSoftDelete) {
        this.ShouldSoftDelete = ShouldSoftDelete;
    }

    public DeleteAuthUserRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteAuthUserRequest(DeleteAuthUserRequest source) {
        if (source.EnvId != null) {
            this.EnvId = new String(source.EnvId);
        }
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Ids != null) {
            this.Ids = new String[source.Ids.length];
            for (int i = 0; i < source.Ids.length; i++) {
                this.Ids[i] = new String(source.Ids[i]);
            }
        }
        if (source.ShouldSoftDelete != null) {
            this.ShouldSoftDelete = new Boolean(source.ShouldSoftDelete);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EnvId", this.EnvId);
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamArraySimple(map, prefix + "Ids.", this.Ids);
        this.setParamSimple(map, prefix + "ShouldSoftDelete", this.ShouldSoftDelete);

    }
}

