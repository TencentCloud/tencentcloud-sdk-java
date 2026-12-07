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
package com.tencentcloudapi.ssm.v20190923.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeAsyncRequestInfoRequest extends AbstractModel {

    /**
    * <p>异步任务ID号</p>
    */
    @SerializedName("FlowID")
    @Expose
    private Long FlowID;

    /**
    * <p>异步任务所属凭据的腾讯云主账号 UIN。</p><p>参数格式：规范的十进制主账号 UIN 字符串。</p><p>不传或传入当前账号 UIN 时，查询当前账号的任务；查询其他账号的任务时，需指定任务所属账号，并满足集团账号关系、管理角色及权限校验。</p>
    */
    @SerializedName("OwnerUin")
    @Expose
    private String OwnerUin;

    /**
     * Get <p>异步任务ID号</p> 
     * @return FlowID <p>异步任务ID号</p>
     */
    public Long getFlowID() {
        return this.FlowID;
    }

    /**
     * Set <p>异步任务ID号</p>
     * @param FlowID <p>异步任务ID号</p>
     */
    public void setFlowID(Long FlowID) {
        this.FlowID = FlowID;
    }

    /**
     * Get <p>异步任务所属凭据的腾讯云主账号 UIN。</p><p>参数格式：规范的十进制主账号 UIN 字符串。</p><p>不传或传入当前账号 UIN 时，查询当前账号的任务；查询其他账号的任务时，需指定任务所属账号，并满足集团账号关系、管理角色及权限校验。</p> 
     * @return OwnerUin <p>异步任务所属凭据的腾讯云主账号 UIN。</p><p>参数格式：规范的十进制主账号 UIN 字符串。</p><p>不传或传入当前账号 UIN 时，查询当前账号的任务；查询其他账号的任务时，需指定任务所属账号，并满足集团账号关系、管理角色及权限校验。</p>
     */
    public String getOwnerUin() {
        return this.OwnerUin;
    }

    /**
     * Set <p>异步任务所属凭据的腾讯云主账号 UIN。</p><p>参数格式：规范的十进制主账号 UIN 字符串。</p><p>不传或传入当前账号 UIN 时，查询当前账号的任务；查询其他账号的任务时，需指定任务所属账号，并满足集团账号关系、管理角色及权限校验。</p>
     * @param OwnerUin <p>异步任务所属凭据的腾讯云主账号 UIN。</p><p>参数格式：规范的十进制主账号 UIN 字符串。</p><p>不传或传入当前账号 UIN 时，查询当前账号的任务；查询其他账号的任务时，需指定任务所属账号，并满足集团账号关系、管理角色及权限校验。</p>
     */
    public void setOwnerUin(String OwnerUin) {
        this.OwnerUin = OwnerUin;
    }

    public DescribeAsyncRequestInfoRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAsyncRequestInfoRequest(DescribeAsyncRequestInfoRequest source) {
        if (source.FlowID != null) {
            this.FlowID = new Long(source.FlowID);
        }
        if (source.OwnerUin != null) {
            this.OwnerUin = new String(source.OwnerUin);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FlowID", this.FlowID);
        this.setParamSimple(map, prefix + "OwnerUin", this.OwnerUin);

    }
}

