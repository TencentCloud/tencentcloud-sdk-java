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
package com.tencentcloudapi.cbs.v20170312.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeRemoteDisksRequest extends AbstractModel {

    /**
    * <p>过滤条件。此参数不支持与 RemoteDiskIds 同时指定。</p>
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
    * <p>一个或多个单副本SSD硬盘ID。此参数不支持与 Filters 同时指定。一次最多传入100个。</p>
    */
    @SerializedName("RemoteDiskIds")
    @Expose
    private String [] RemoteDiskIds;

    /**
     * Get <p>过滤条件。此参数不支持与 RemoteDiskIds 同时指定。</p> 
     * @return Filters <p>过滤条件。此参数不支持与 RemoteDiskIds 同时指定。</p>
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>过滤条件。此参数不支持与 RemoteDiskIds 同时指定。</p>
     * @param Filters <p>过滤条件。此参数不支持与 RemoteDiskIds 同时指定。</p>
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>一个或多个单副本SSD硬盘ID。此参数不支持与 Filters 同时指定。一次最多传入100个。</p> 
     * @return RemoteDiskIds <p>一个或多个单副本SSD硬盘ID。此参数不支持与 Filters 同时指定。一次最多传入100个。</p>
     */
    public String [] getRemoteDiskIds() {
        return this.RemoteDiskIds;
    }

    /**
     * Set <p>一个或多个单副本SSD硬盘ID。此参数不支持与 Filters 同时指定。一次最多传入100个。</p>
     * @param RemoteDiskIds <p>一个或多个单副本SSD硬盘ID。此参数不支持与 Filters 同时指定。一次最多传入100个。</p>
     */
    public void setRemoteDiskIds(String [] RemoteDiskIds) {
        this.RemoteDiskIds = RemoteDiskIds;
    }

    public DescribeRemoteDisksRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeRemoteDisksRequest(DescribeRemoteDisksRequest source) {
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
        }
        if (source.RemoteDiskIds != null) {
            this.RemoteDiskIds = new String[source.RemoteDiskIds.length];
            for (int i = 0; i < source.RemoteDiskIds.length; i++) {
                this.RemoteDiskIds[i] = new String(source.RemoteDiskIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamArraySimple(map, prefix + "RemoteDiskIds.", this.RemoteDiskIds);

    }
}

