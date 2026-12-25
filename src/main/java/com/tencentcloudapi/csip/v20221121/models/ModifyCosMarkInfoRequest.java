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

public class ModifyCosMarkInfoRequest extends AbstractModel {

    /**
    * <p>需要修改的存储桶列表</p>
    */
    @SerializedName("BucketNameSet")
    @Expose
    private CosBucketInfo [] BucketNameSet;

    /**
    * <p>备注信息</p>
    */
    @SerializedName("MarkInfo")
    @Expose
    private String MarkInfo;

    /**
    * <p>集团账号的成员id</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
     * Get <p>需要修改的存储桶列表</p> 
     * @return BucketNameSet <p>需要修改的存储桶列表</p>
     */
    public CosBucketInfo [] getBucketNameSet() {
        return this.BucketNameSet;
    }

    /**
     * Set <p>需要修改的存储桶列表</p>
     * @param BucketNameSet <p>需要修改的存储桶列表</p>
     */
    public void setBucketNameSet(CosBucketInfo [] BucketNameSet) {
        this.BucketNameSet = BucketNameSet;
    }

    /**
     * Get <p>备注信息</p> 
     * @return MarkInfo <p>备注信息</p>
     */
    public String getMarkInfo() {
        return this.MarkInfo;
    }

    /**
     * Set <p>备注信息</p>
     * @param MarkInfo <p>备注信息</p>
     */
    public void setMarkInfo(String MarkInfo) {
        this.MarkInfo = MarkInfo;
    }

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

    public ModifyCosMarkInfoRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyCosMarkInfoRequest(ModifyCosMarkInfoRequest source) {
        if (source.BucketNameSet != null) {
            this.BucketNameSet = new CosBucketInfo[source.BucketNameSet.length];
            for (int i = 0; i < source.BucketNameSet.length; i++) {
                this.BucketNameSet[i] = new CosBucketInfo(source.BucketNameSet[i]);
            }
        }
        if (source.MarkInfo != null) {
            this.MarkInfo = new String(source.MarkInfo);
        }
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "BucketNameSet.", this.BucketNameSet);
        this.setParamSimple(map, prefix + "MarkInfo", this.MarkInfo);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);

    }
}

