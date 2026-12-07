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
package com.tencentcloudapi.dts.v20211206.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeMigrateAccountListRequest extends AbstractModel {

    /**
    * <p>任务ID</p>
    */
    @SerializedName("JobId")
    @Expose
    private String JobId;

    /**
    * <p>账号</p>
    */
    @SerializedName("Account")
    @Expose
    private String Account;

    /**
    * <p>分页</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>页大小</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
     * Get <p>任务ID</p> 
     * @return JobId <p>任务ID</p>
     */
    public String getJobId() {
        return this.JobId;
    }

    /**
     * Set <p>任务ID</p>
     * @param JobId <p>任务ID</p>
     */
    public void setJobId(String JobId) {
        this.JobId = JobId;
    }

    /**
     * Get <p>账号</p> 
     * @return Account <p>账号</p>
     */
    public String getAccount() {
        return this.Account;
    }

    /**
     * Set <p>账号</p>
     * @param Account <p>账号</p>
     */
    public void setAccount(String Account) {
        this.Account = Account;
    }

    /**
     * Get <p>分页</p> 
     * @return Limit <p>分页</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>分页</p>
     * @param Limit <p>分页</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>页大小</p> 
     * @return Offset <p>页大小</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>页大小</p>
     * @param Offset <p>页大小</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    public DescribeMigrateAccountListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeMigrateAccountListRequest(DescribeMigrateAccountListRequest source) {
        if (source.JobId != null) {
            this.JobId = new String(source.JobId);
        }
        if (source.Account != null) {
            this.Account = new String(source.Account);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "JobId", this.JobId);
        this.setParamSimple(map, prefix + "Account", this.Account);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);

    }
}

