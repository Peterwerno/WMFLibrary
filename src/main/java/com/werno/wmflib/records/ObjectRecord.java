/*
 * WMFLibrary
 * Copyright (C) 2010 Peter Werno
 *
 * This library is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public
 * License along with this library; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston, MA 02110-1301 USA
 *
 * Contact the Author at peter at werno dot com
 * Peter Werno
 *
 * ObjectRecord.java
 *
 * Created on: 23-Feb-2010 20:56
 */

package com.werno.wmflib.records;

/**
 * This class can be uaed as base class for all those that implement an OBJECT
 * record, as it provides the default function(s)
 *
 * @author Peter Werno
 */
public abstract class ObjectRecord implements Record {
    @Override
    public boolean isObject() {
        return true;
    }
}
